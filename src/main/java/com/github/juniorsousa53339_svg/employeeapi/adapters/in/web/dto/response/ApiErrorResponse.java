package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.dto.response;

import java.time.Instant;
import java.util.List;

/** Contrato público e consistente para erros HTTP da API. */
public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> details
) {
}
