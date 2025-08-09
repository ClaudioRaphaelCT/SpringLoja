package com.raphael.loja.advice;

import com.raphael.loja.dto.exception.GlobalExceptionHandlerResponse;
import com.raphael.loja.dto.exception.NotFoundExceptionDTO;
import com.raphael.loja.exception.NotFoundException;
import com.raphael.loja.util.MessageBusinessService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {
    private final MessageBusinessService messageBusinessService;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GlobalExceptionHandlerResponse> globalExceptionHandler(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            var msg = messageBusinessService.getMessage(error.getDefaultMessage());
            erros.put(error.getField(), msg.mensagem());
        });
        GlobalExceptionHandlerResponse response = new GlobalExceptionHandlerResponse(
                LocalDateTime.now(),
                "Erro na requisição",
                erros
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<NotFoundExceptionDTO> notFoundException(NotFoundException ex) {
        var response = new NotFoundExceptionDTO(
                LocalDateTime.now(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
