/// # Usuário
/// > Registra usuários da biblioteca com nome válido e e-mail como identidade pública única.
///
/// ## Boundary
/// - `registrar-usuario` — registra um usuário com nome e e-mail válidos
///
/// ## Requirements
///
/// ### R1: Registrar usuário
/// - R1.1 — Quando um nome com 8 a 80 caracteres Unicode após a remoção de espaços das extremidades e um e-mail sem espaços internos, com partes local e de domínio não vazias separadas por um único `@`, e ainda não utilizado por outro usuário forem informados, a capacidade deverá registrar o usuário com o nome sem espaços nas extremidades e com o e-mail sem espaços nas extremidades e em minúsculas como identidade pública única.
/// - R1.2 — Se o nome estiver ausente ou tiver menos de 8 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
/// - R1.3 — Se o nome tiver mais de 80 caracteres Unicode após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
/// - R1.4 — Se já existir usuário registrado com o mesmo e-mail após a remoção de espaços das extremidades e a conversão para minúsculas, então a capacidade deverá rejeitar o registro.
/// - R1.5 — Se o e-mail estiver ausente ou não for composto por partes local e de domínio não vazias separadas por um único `@`, sem espaços internos, após a remoção de espaços das extremidades, então a capacidade deverá rejeitar o registro.
///
/// ## Entities
/// - Usuário
///
/// ## Out of scope
/// - Consulta, atualização, remoção e bloqueio de usuários
/// - Dados cadastrais além do nome e do e-mail
/// - Autenticação, autorização e credenciais de acesso
package com.example.demo.usuario;
