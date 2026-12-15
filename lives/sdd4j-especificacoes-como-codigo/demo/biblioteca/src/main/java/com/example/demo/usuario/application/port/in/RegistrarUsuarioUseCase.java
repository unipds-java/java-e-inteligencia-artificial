package com.example.demo.usuario.application.port.in;

import com.example.demo.usuario.UsuarioRequirement;
import com.example.demo.usuario.domain.Usuario;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_1;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_2;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_3;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_4;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_5;

public interface RegistrarUsuarioUseCase {

    @UsuarioRequirement({R1_1, R1_2, R1_3, R1_4, R1_5})
    Usuario registrarUsuario(String nome, String email);
}
