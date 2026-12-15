package com.example.demo.usuario.adapter.out.persistence;

import com.example.demo.usuario.application.port.out.UsuarioRepository;
import com.example.demo.usuario.domain.Usuario;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUsuarioRepository implements UsuarioRepository {

    final Map<String, Usuario> usuarios = new ConcurrentHashMap<>();

    @Override
    public boolean existeComEmail(String email) {
        return usuarios.containsKey(email);
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        usuarios.put(usuario.email(), usuario);
        return usuario;
    }

    public int quantidade() {
        return usuarios.size();
    }
}
