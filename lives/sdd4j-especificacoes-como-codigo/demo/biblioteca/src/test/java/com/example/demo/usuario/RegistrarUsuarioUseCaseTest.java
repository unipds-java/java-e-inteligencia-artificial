package com.example.demo.usuario;

import com.example.demo.usuario.adapter.out.persistence.InMemoryUsuarioRepository;
import com.example.demo.usuario.application.port.in.RegistrarUsuarioUseCase;
import com.example.demo.usuario.application.service.UsuarioService;
import com.example.demo.usuario.domain.RegistroUsuarioRejeitadoException;
import com.example.demo.usuario.domain.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;
import java.util.stream.Stream;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_1;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_2;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_3;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_4;
import static com.example.demo.usuario.UsuarioRequirement.Rn.R1_5;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class RegistrarUsuarioUseCaseTest {

    InMemoryUsuarioRepository repository;
    RegistrarUsuarioUseCase useCase;

    @BeforeEach
    void setUp() {
        repository = new InMemoryUsuarioRepository();
        useCase = new UsuarioService(repository);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("registrarUsuarioCasos")
    void registrarUsuario(UsuarioRequirement.Rn requisito, String nome, String email,
                          List<UsuarioCadastrado> usuariosExistentes, boolean deveRegistrar,
                          String nomeEsperado, String emailEsperado) {
        var existentes = usuariosExistentes.stream()
                .map(existente -> repository.salvar(Usuario.registrar(existente.nome(), existente.email())))
                .toList();

        if (deveRegistrar) {
            var usuario = useCase.registrarUsuario(nome, email);

            assertThat(usuario.nome()).as(descricao(requisito)).isEqualTo(nomeEsperado);
            assertThat(usuario.email()).as(descricao(requisito)).isEqualTo(emailEsperado);
            assertThat(existentes).extracting(Usuario::email).doesNotContain(usuario.email());
            assertThat(repository.quantidade()).as(descricao(requisito)).isEqualTo(existentes.size() + 1);
            return;
        }

        assertThatThrownBy(() -> useCase.registrarUsuario(nome, email))
                .as(descricao(requisito))
                .isInstanceOf(RegistroUsuarioRejeitadoException.class);
        assertThat(repository.quantidade()).as(descricao(requisito)).isEqualTo(existentes.size());
    }

    static Stream<Arguments> registrarUsuarioCasos() {
        var nomeCom80CaracteresUnicode = "😀" + "A".repeat(79);
        return Stream.of(
                arguments(R1_1, "  João Silva  ", "  JOAO@EXEMPLO.COM  ",
                        List.of(cadastro("Maria de Souza", "maria@exemplo.com")), true,
                        "João Silva", "joao@exemplo.com"),
                arguments(R1_1, "A".repeat(8), "minimo@exemplo.com", List.of(), true,
                        "A".repeat(8), "minimo@exemplo.com"),
                arguments(R1_1, "  " + nomeCom80CaracteresUnicode + "  ", "maximo@exemplo.com", List.of(), true,
                        nomeCom80CaracteresUnicode, "maximo@exemplo.com"),
                arguments(R1_1, "João da Silva", "joao.silva@exemplo.com",
                        List.of(cadastro("João da Silva", "joao@exemplo.com")), true,
                        "João da Silva", "joao.silva@exemplo.com"),
                arguments(R1_2, null, "valido@exemplo.com", List.of(), false, null, null),
                arguments(R1_2, "  Ana  ", "valido@exemplo.com", List.of(), false, null, null),
                arguments(R1_2, "😀" + "A".repeat(3), "valido@exemplo.com", List.of(), false, null, null),
                arguments(R1_2, "A".repeat(7), "valido@exemplo.com", List.of(), false, null, null),
                arguments(R1_3, "A".repeat(81), "valido@exemplo.com", List.of(), false, null, null),
                arguments(R1_4, "João Silva", "  MARIA@EXEMPLO.COM  ",
                        List.of(cadastro("Maria de Souza", "maria@exemplo.com")), false, null, null),
                arguments(R1_5, "João Silva", null, List.of(), false, null, null),
                arguments(R1_5, "João Silva", "sem-arroba", List.of(), false, null, null),
                arguments(R1_5, "João Silva", "@dominio.com", List.of(), false, null, null),
                arguments(R1_5, "João Silva", "local@", List.of(), false, null, null),
                arguments(R1_5, "João Silva", "com espaco@dominio.com", List.of(), false, null, null),
                arguments(R1_5, "João Silva", "local@@dominio.com", List.of(), false, null, null)
        );
    }

    static UsuarioCadastrado cadastro(String nome, String email) {
        return new UsuarioCadastrado(nome, email);
    }

    static String descricao(UsuarioRequirement.Rn requisito) {
        return "%s — %s".formatted(requisito, requisito.statement());
    }

    record UsuarioCadastrado(String nome, String email) {
    }
}
