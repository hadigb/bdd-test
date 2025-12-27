package com.dotin.config;

import com.dotin.dto.BaseResponse;
import com.dotin.exeption.AppException;
import com.dotin.shared.RsCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author h.ghahramanzadeh on  11/16/2025
 */

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final ExceptionMessageSource exceptionMessageSource = new ExceptionMessageSource();

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
    public ResponseEntity<Void> handleNoHandlerFoundException() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Void> handleMethodNotSupportedException() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
    }

    @ExceptionHandler({BindException.class, MissingServletRequestParameterException.class})
    public ResponseEntity<String> handleBindException(MissingServletRequestParameterException ex) {
        String err = exceptionMessageSource.getMessage(ex.getMessage(), null, Locale.getDefault());
        return ResponseEntity.badRequest().body(err);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public @ResponseBody ResponseEntity<BaseResponse<?>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream().map(e -> exceptionMessageSource.getMessage(Objects.requireNonNull(e.getDefaultMessage()), e.getArguments(), Locale.getDefault())).collect(Collectors.joining(", "));
        return ResponseEntity.badRequest().body(new BaseResponse<>().unSuccessResponse(errorMessage, RsCode.INVALID_REQUEST_PARAMETERS.getCode()));
    }

    @ExceptionHandler(AppException.class)
    public @ResponseBody ResponseEntity<BaseResponse<?>> handleNegaraExceptions(AppException ex) {
        String errorMessage = exceptionMessageSource.getMessage(Objects.requireNonNull(ex.getMessage()), ex.getArg(), Locale.getDefault());
        logger.error("error happened : {} response with error body ; {}", ex.getMessage(), errorMessage);
        return ResponseEntity.badRequest().body(new BaseResponse<>().unSuccessResponse(errorMessage, ex.getCode()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        logger.error("error happened : {}", ex.getMessage());
        return ResponseEntity.internalServerError().build();
    }
}
