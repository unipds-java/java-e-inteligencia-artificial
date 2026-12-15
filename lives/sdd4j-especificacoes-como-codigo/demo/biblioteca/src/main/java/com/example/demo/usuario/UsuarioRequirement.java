package com.example.demo.usuario;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// Generated from the capability spec in [com.example.demo.usuario] — do not edit.
/// Marks the boundary method or test that realizes the given requirement statements.
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface UsuarioRequirement {

    /// One constant per statement id in the spec's `## Requirements`.
    enum Rn {
        /// Quando um nome com 8 a 80 caracteres Unicode após a remoção de espaços das extremidades e um e-mail sem espaços internos, com partes local e de domínio não vazias separadas por um único `@`, e ainda não utilizado por outro usuário forem informados, a capacidade deverá registrar o usuário com o nome sem espaços nas extremidades e com o e-mail sem espaços nas extremidades e em minúsculas como identidade pública única.
        R1_1("R1.1", "Quando um nome com 8 a 80 caracteres Unicode após a remoção de espaços das extremidades e um e-mail sem espaços internos, com partes local e de domínio não vazias separadas por um único `@`, e ainda não utilizado por outro usuário forem informados, a capacidade deverá registrar o usuário com o nome sem espaços nas extremidades e com o e-mail sem espaços nas extremidades e em minúsculas como identidade pública única."),
        /// Se o nome estiver ausente ou tiver menos de 8 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
        R1_2("R1.2", "Se o nome estiver ausente ou tiver menos de 8 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro."),
        /// Se o nome tiver mais de 80 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
        R1_3("R1.3", "Se o nome tiver mais de 80 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro."),
        /// Se já existir usuário registrado com o mesmo e-mail após a remoção de espaços das extremidades e a conversão para minúsculas, então a capacidade deverá rejeitar o registro.
        R1_4("R1.4", "Se já existir usuário registrado com o mesmo e-mail após a remoção de espaços das extremidades e a conversão para minúsculas, então a capacidade deverá rejeitar o registro."),
        /// Se o e-mail estiver ausente ou não for composto por partes local e de domínio não vazias separadas por um único `@`, sem espaços internos, após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
        R1_5("R1.5", "Se o e-mail estiver ausente ou não for composto por partes local e de domínio não vazias separadas por um único `@`, sem espaços internos, após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.");

        final String id;
        final String statement;

        Rn(String id, String statement) {
            this.id = id;
            this.statement = statement;
        }

        public String statement() {
            return statement;
        }

        @Override
        public String toString() {
            return id;
        }
    }

    Rn[] value();
}
