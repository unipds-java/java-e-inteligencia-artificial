package com.example.demo.usuario.application.service;

import com.example.demo.usuario.application.port.in.RegistrarUsuarioUseCase;
import com.example.demo.usuario.application.port.out.UsuarioRepository;
import com.example.demo.usuario.domain.RegistroUsuarioRejeitadoException;
import com.example.demo.usuario.domain.Usuario;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements RegistrarUsuarioUseCase {

    final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public synchronized Usuario registrarUsuario(String nome, String email) {
        var usuario = Usuario.registrar(nome, email);
        if (repository.existeComEmail(usuario.email())) {
            throw new RegistroUsuarioRejeitadoException("já existe usuário registrado com esse e-mail");
        }
        return repository.salvar(usuario);
    }
}
