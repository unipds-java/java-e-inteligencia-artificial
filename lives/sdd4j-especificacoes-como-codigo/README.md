# Live UniPDS — SDD na Prática: especificações como código

**SDD na prática — Além do Markdown: especificações como código**

Live realizada em **14/12/2026** sobre **SDD4J**, um workflow open source de Spec-Driven Development para Java que incorpora especificações ao próprio código-fonte e as mantém evoluindo junto com o software.

---

## Conteúdo

### `slides/` — Apresentação da live

- [`sdd4j_especificacoes_como_codigo.pdf`](./slides/sdd4j_especificacoes_como_codigo.pdf) — apresentação utilizada durante a live (13 slides).

### `demo/biblioteca/` — Projeto construído na demonstração

Projeto **Spring Boot** criado ao vivo a partir do Spring Initializr e renomeado para `biblioteca`. A demonstração percorreu o ciclo SDD4J `setup → new → apply → verify` usando a capacidade `usuario`.

O projeto demonstra:

- especificação co-localizada em `package-info.java`;
- requisitos em EARS em português;
- arquitetura hexagonal;
- rastreabilidade por annotation com enum `Rn`;
- testes parametrizados derivados dos requisitos;
- identificação e tratamento de drift entre especificação e implementação;
- evolução controlada da especificação.

A capacidade `emprestimo` faz parte do domínio planejado da API de biblioteca, mas **não foi implementada nesta demonstração**.

## O que aconteceu na demo

1. O projeto foi gerado com Spring Boot 4.2.0, Maven, Java 25 e Spring MVC.
2. As skills foram instaladas no projeto com:
   ```bash
   npx skills add soujava/agent-skills
   ```
3. `/sdd4j setup` registrou:
   - arquitetura hexagonal;
   - especificação em português;
   - rastreabilidade por annotation com enum `Rn`.
4. `/sdd4j new usuario` criou a especificação da capacidade `usuario`.
5. `/sdd4j apply usuario` foi usado para convergir e implementar a capacidade com persistência em memória, boundary REST e testes rastreáveis.
6. `/sdd4j verify usuario` identificou um drift semântico no tamanho mínimo do nome.
7. A especificação evoluiu explicitamente para o novo parâmetro de negócio.
8. Depois, usando `/sdd4j new usuario`, a especificação evoluiu novamente para incluir e-mail como identidade pública única.
9. `/sdd4j apply usuario` foi usado novamente para convergir a implementação para o novo contrato.

## Estado final da implementação

- Endpoint: `POST /api/v1/usuarios`
- Persistência: em memória
- Identidade pública: e-mail normalizado
- Normalização do e-mail: remoção de espaços das extremidades e conversão para minúsculas
- Unicidade: por e-mail normalizado; nomes podem se repetir
- Requisitos rastreáveis: `R1.1` a `R1.5`
- Verificação final: 17 testes executados, 0 falhas, 0 erros

Pontos principais do código:

- Spec da capacidade: [`demo/biblioteca/src/main/java/com/example/demo/usuario/package-info.java`](./demo/biblioteca/src/main/java/com/example/demo/usuario/package-info.java)
- Rastreabilidade: [`demo/biblioteca/src/main/java/com/example/demo/usuario/UsuarioRequirement.java`](./demo/biblioteca/src/main/java/com/example/demo/usuario/UsuarioRequirement.java)
- Testes EARS: [`demo/biblioteca/src/test/java/com/example/demo/usuario/RegistrarUsuarioUseCaseTest.java`](./demo/biblioteca/src/test/java/com/example/demo/usuario/RegistrarUsuarioUseCaseTest.java)
- Configuração do workflow: [`demo/biblioteca/AGENTS.md`](./demo/biblioteca/AGENTS.md)
- Lock das skills: [`demo/biblioteca/skills-lock.json`](./demo/biblioteca/skills-lock.json)

## Como executar

Pré-requisito: **Java 25**.

```bash
cd demo/biblioteca
./mvnw test
./mvnw spring-boot:run
```

Exemplo de requisição:

```bash
curl -X POST http://localhost:8080/api/v1/usuarios \
  -H 'Content-Type: application/json' \
  -d '{"nome":"João Silva","email":"joao@exemplo.com"}'
```

Resposta esperada em caso de sucesso: status `201 Created` com `nome` e `email` normalizados.

---

**UNIPDS — Pós-Graduação em Java + Inteligência Artificial**
