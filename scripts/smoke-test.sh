#!/usr/bin/env bash
# Chama a API em execução e confere o contrato HTTP. Uso: smoke-test.sh [URL]
set -u
BASE="${1:-http://localhost:8080}"
EMAIL="smoke.$$.$(date +%s)@empresa.com"
FALHAS=0

checar() { # descrição, status esperado, argumentos do curl
    local nome="$1" esperado="$2"; shift 2
    local obtido
    obtido=$(curl -s -o /dev/null -w '%{http_code}' "$@")
    if [ "$obtido" = "$esperado" ]; then
        echo "OK     $nome ($obtido)"
    else
        echo "FALHOU $nome (esperado $esperado, obtido $obtido)"
        FALHAS=$((FALHAS + 1))
    fi
}

json() { printf '{"name":"%s","email":"%s","department":"%s"}' "$1" "$2" "$3"; }
CT='Content-Type: application/json'

resposta=$(curl -s -X POST "$BASE/employees" -H "$CT" -d "$(json Smoke "$EMAIL" TI)")
ID=$(printf '%s' "$resposta" | sed -n 's/.*"id":\([0-9]*\).*/\1/p')
if [ -z "$ID" ]; then
    echo "FALHOU cadastro: $resposta"
    exit 1
fi
echo "OK     CA-02 cadastrar (id $ID)"

checar "CA-06 e-mail duplicado" 409 -X POST "$BASE/employees" -H "$CT" -d "$(json Outro "$EMAIL" RH)"
checar "CA-04 campos em branco" 400 -X POST "$BASE/employees" -H "$CT" -d "$(json '' '' '')"
checar "CA-05 e-mail inválido" 400 -X POST "$BASE/employees" -H "$CT" -d "$(json Ana invalido TI)"
checar "CA-01 listar" 200 "$BASE/employees"
checar "CA-10 atualizar com PUT" 200 -X PUT "$BASE/employees/$ID" -H "$CT" -d "$(json Smoke "$EMAIL" RH)"
checar "CA-03 remover" 204 -X DELETE "$BASE/employees/$ID"
checar "CA-07 remover inexistente" 404 -X DELETE "$BASE/employees/$ID"
checar "CA-08 OpenAPI" 200 "$BASE/v3/api-docs"

echo "Falhas: $FALHAS"
[ "$FALHAS" -eq 0 ]
