# AGENTS.md

## Projeto

Biblioteca — API REST para empréstimos de livros. Projeto greenfield da demonstração “SDD na prática — Além do Markdown: especificações como código”.

O domínio é propositalmente simples. Priorize clareza das regras de negócio, rastreabilidade e feedback executável em vez de infraestrutura desnecessária.

Estado atual: capacidade `usuario` implementada com arquitetura hexagonal e persistência em memória; capacidade `emprestimo` ainda não implementada. Não presuma persistência durável, validação por Bean Validation ou migrações de banco; quando uma capacidade exigir essas dependências, adicione-as explicitamente ao `pom.xml` e atualize este arquivo.

## Stack

- Java 25
- Spring Boot 4.2.0 com Spring MVC
- Maven Wrapper (`./mvnw`)
- JUnit 5 + Spring Boot Test

Pacote base atual: `com.example.demo`; coordenadas Maven atuais: `com.example:demo`. Não misture outro pacote base nem renomeie as coordenadas sem refatoração explícita da aplicação inteira.

## Comandos

```shell
./mvnw test              # testes — verificação obrigatória antes de concluir mudanças
./mvnw verify            # verificação completa do ciclo Maven
./mvnw spring-boot:run   # executar localmente
./mvnw package           # empacotar
```

A capacidade `emprestimo` registra e renova empréstimos de exemplares da biblioteca. Termos do domínio devem usar a linguagem ubíqua em português; em identificadores Java, use ASCII/camelCase sem acentos (`Emprestimo`, `registrarEmprestimo`). Endpoints e textos de especificação podem usar formas como `emprestimo` e `registrar-emprestimo` conforme o formato exigido.

Estão fora de escopo até nova decisão explícita: devolução de exemplares, reservas, multas e notificações.

## Convenções de código

- Use Java 25 idiomático: records para DTOs e valores imutáveis, `var` quando melhorar a legibilidade, tipos pequenos e focados.
- Prefira injeção por construtor; não use Lombok.
- Identificadores de domínio usam português ASCII; termos puramente técnicos podem usar inglês quando forem mais claros.
- Mantenha controllers finos; valide entrada na boundary e regras invariantes no control/domain.
- Use `ProblemDetail` para erros da API, mantendo campos e status HTTP consistentes.
- Não adicione dependências sem necessidade. Persistência, Bean Validation e Flyway ainda não estão configuradas neste esqueleto.
- Testes devem ser legíveis e orientados a comportamento; prefira AssertJ para asserções.
- Documentação, especificações e mensagens voltadas ao usuário em português.

## SDD4J

Spec source:
- format: `package-info.java` com Markdown doc comments (`///`)
- source root: `src/main/java`
- requirements style: EARS
- trace ids: `R<n>.<m>`

Spec language:
- default: `pt-BR`
- requirements: EARS localizados em português, mantendo ids estruturais estáveis

Architecture layout:
- skill: `sdd4j-hexagonal`
- scope: primary project architecture
- base package: `com.example.demo`
- module package pattern: `com.example.demo.<capability>`
- test package mirrors main package: true
- domain package: `domain`
- inbound port package: `application.port.in`
- outbound port package: `application.port.out`
- use case package: `application.service`
- driving adapter package: `adapter.in`
- driven adapter package: `adapter.out`
- boundary operations map to inbound port operations in `application.port.in`
- entities map to contract-relevant types in `domain`
- implementation details outside the spec: `application.service`, `application.port.out`, `adapter.in`, `adapter.out`

Stack:
- skill: `spring-boot-server`
- build tool: Maven Wrapper
- verification command: `./mvnw test`

Traceability:
- trace convention: per-capability `{Capability}Requirement` annotation with a nested `Rn` enum; enum constants (e.g. `R1_2`) resolve to the literal `Rn.m` id
- requirement id must resolve to its exact runner-visible `Rn.m` form through a display name, case label, symbol, or annotation consumed by the test/reporting infrastructure
- a normalized Java identifier such as `R1_2` is valid only when the configured infrastructure resolves and displays it as `R1.2`
- JavaDoc and comments alone do not count
