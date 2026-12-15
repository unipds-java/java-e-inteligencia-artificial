package com.example.demo.usuario.application.port.out;

import com.example.demo.usuario.domain.Usuario;

public interface UsuarioRepository {

    boolean existeComEmail(String email);

    Usuario salvar(Usuario usuario);
}
