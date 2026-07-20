package com.example.crud_produtos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProdutoNotFoundException.class)
        public ResponseEntity<?> e (ProdutoNotFoundException e){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND).body(e.getMessage());

    }
}
