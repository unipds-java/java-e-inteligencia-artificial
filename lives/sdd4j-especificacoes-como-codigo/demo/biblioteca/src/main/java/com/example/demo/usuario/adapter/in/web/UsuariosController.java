package com.example.demo.usuario.adapter.in.web;

import com.example.demo.usuario.application.port.in.RegistrarUsuarioUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuariosController {

    final RegistrarUsuarioUseCase registrarUsuario;

    public UsuariosController(RegistrarUsuarioUseCase registrarUsuario) {
        this.registrarUsuario = registrarUsuario;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody RegistrarUsuarioRequest request) {
        var nome = request == null ? null : request.nome();
        var email = request == null ? null : request.email();
        var usuario = registrarUsuario.registrarUsuario(nome, email);
        var response = new UsuarioResponse(usuario.email(), usuario.nome());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
