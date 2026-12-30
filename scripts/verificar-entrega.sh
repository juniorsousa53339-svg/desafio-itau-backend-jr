#!/usr/bin/env bash
# Build com testes, sobe a aplicação em uma porta livre, testa por HTTP e a encerra.
set -eu
cd "$(dirname "$0")/.."
PORT="${PORT:-18080}"
LOG=target/verificar-entrega.log

if curl -s -o /dev/null "http://localhost:$PORT"; then
    echo "A porta $PORT já está em uso. Defina outra com PORT=..."
    exit 1
fi

./mvnw -B -q clean verify
echo "OK     build e testes"

java -XX:-UseContainerSupport -jar target/*.jar \
    --spring.profiles.active=h2 --server.port="$PORT" > "$LOG" 2>&1 &
APP_PID=$!
trap 'kill "$APP_PID" 2>/dev/null || true' EXIT

for _ in $(seq 60); do
    curl -s -o /dev/null "http://localhost:$PORT/employees" && break
    sleep 1
done

bash scripts/smoke-test.sh "http://localhost:$PORT"
