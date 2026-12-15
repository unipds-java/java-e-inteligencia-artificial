package com.example.demo.usuario.adapter.in.web;

import com.example.demo.usuario.domain.RegistroUsuarioRejeitadoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class UsuarioExceptionHandler {

    @ExceptionHandler(RegistroUsuarioRejeitadoException.class)
    ProblemDetail registroRejeitado(RegistroUsuarioRejeitadoException exception) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, exception.getMessage());
        problem.setTitle("Registro de usuário rejeitado");
        return problem;
    }
}
