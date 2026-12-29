package com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.handler;

import com.github.juniorsousa53339_svg.employeeapi.adapters.in.web.exception.ApiErrorResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Traduz exceções de domínio e validação em respostas HTTP padronizadas. */
@RestControllerAdvice
public abstract class GlobalExceptionHandler {

    public abstract ApiErrorResponse handleValidationException(Exception exception);

    public abstract ApiErrorResponse handleDomainException(Exception exception);
}
