package com.example.demo.usuario.domain;

import java.util.Locale;
import java.util.regex.Pattern;

public record Usuario(String email, String nome) {

    public static final int TAMANHO_MINIMO_NOME = 8;
    static final int TAMANHO_MAXIMO_NOME = 80;
    static final Pattern FORMATO_EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+$");

    public Usuario {
        email = normalizarEmail(email);
        nome = normalizarNome(nome);
    }

    public static Usuario registrar(String nome, String email) {
        return new Usuario(email, nome);
    }

    static String normalizarNome(String nome) {
        if (nome == null) {
            throw new RegistroUsuarioRejeitadoException("o nome é obrigatório");
        }
        var nomeNormalizado = nome.strip();
        var tamanho = nomeNormalizado.codePointCount(0, nomeNormalizado.length());
        if (tamanho < TAMANHO_MINIMO_NOME) {
            throw new RegistroUsuarioRejeitadoException("o nome deve ter no mínimo 8 caracteres");
        }
        if (tamanho > TAMANHO_MAXIMO_NOME) {
            throw new RegistroUsuarioRejeitadoException("o nome deve ter no máximo 80 caracteres");
        }
        return nomeNormalizado;
    }

    static String normalizarEmail(String email) {
        if (email == null) {
            throw new RegistroUsuarioRejeitadoException("o e-mail é obrigatório");
        }
        var emailNormalizado = email.strip().toLowerCase(Locale.ROOT);
        if (!FORMATO_EMAIL.matcher(emailNormalizado).matches()) {
            throw new RegistroUsuarioRejeitadoException("o e-mail deve ter formato local@dominio");
        }
        return emailNormalizado;
    }
}
