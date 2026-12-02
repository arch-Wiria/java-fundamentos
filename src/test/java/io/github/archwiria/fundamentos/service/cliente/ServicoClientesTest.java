package io.github.archwiria.fundamentos.service.cliente;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.cliente.Email;
import io.github.archwiria.fundamentos.repository.cliente.RepositorioClientes;
import io.github.archwiria.fundamentos.repository.cliente.RepositorioClientesEmMemoria;

class ServicoClientesTest {

	private RepositorioClientes repositorio;
	private ServicoClientes servico;

	@BeforeEach
	void preparar() {

		repositorio = new RepositorioClientesEmMemoria();
		servico = new ServicoClientes(repositorio);

	}

	@Test
	void deveCadastrarClienteNoRepositorioRecebido() {
		Cliente cadastrado = servico.cadastrar("Antonio", "    ANTONIO@EMAIL.COM    ");

		assertEquals("Antonio", cadastrado.getNome());
		assertEquals(new Email("antonio@email.com"), cadastrado.getEmail());
		assertSame(cadastrado, repositorio.buscarPorId(cadastrado.getId()).orElseThrow());
		assertEquals(1, servico.quantidadeDeClientes());

	}

	@Test
	void naoDeveCriarServicoSemRepositorio() {

		assertThrows(IllegalArgumentException.class, () -> new ServicoClientes(null));

	}

	@Test
	void naoDeveSalvarClienteComEmailInvalido() {

		assertThrows(IllegalArgumentException.class, () -> servico.cadastrar("Antonio", "email-invalido"));

		assertEquals(0, repositorio.quantidade());

	}

	@Test
	void naoDeveSalvarClienteComNomeInvalido() {

		assertThrows(IllegalArgumentException.class, () -> servico.cadastrar("   ", "antonio@email.com"));

		assertEquals(0, repositorio.quantidade());

	}

	@Test
	void naoDeveSubstituirClienteQuandoEmailForDuplicado() {

		Cliente original = servico.cadastrar("Antonio", "antonio@email.com");

		assertThrows(IllegalArgumentException.class,
				() -> servico.cadastrar("Outro Cliente", "   ANTONIO@EMAIL.COM   "));

		assertEquals(1, repositorio.quantidade());
		assertSame(original, repositorio.buscarPorEmail(new Email("antonio@email.com")).orElseThrow());

	}

	@Test
	void deveBuscarClientePorId() {
		Cliente cadastrado = servico.cadastrar("Antonio", "antonio@email.com");

		assertSame(cadastrado, servico.buscarPorId(cadastrado.getId()).orElseThrow());

	}

	@Test
	void deveRetornarVazioQuandoIdNaoExistir() {
		assertTrue(servico.buscarPorId(UUID.randomUUID()).isEmpty());
	}

	@Test
	void deveBuscarClienteNormalizandoEmail() {
		Cliente cadastrado = servico.cadastrar("Antonio", "antonio@email.com");

		assertSame(cadastrado, servico.buscarPorEmail("   ANTONIO@EMAIL.COM   ").orElseThrow());

	}

	@Test
	void deveRetornarVazioQuandoEmailNaoExistir() {
		assertTrue(servico.buscarPorEmail("ausente@email.com").isEmpty());
	}

	@Test
	void deveListarClientesNaOrdemDeCadastro() {
		Cliente primeiro = servico.cadastrar("Primeiro", "primeiro@email.com");

		Cliente segundo = servico.cadastrar("Segundo", "segundo@email.com");

		assertEquals(List.of(primeiro, segundo), servico.listarTodos());

	}

	@Test
	void deveObterClienteException() {
		Cliente cadastrado = servico.cadastrar("Antonio", "antonio@email.com");

		Cliente encontrado = servico.obterPorId(cadastrado.getId());

		assertSame(cadastrado, encontrado);
	}

	@Test
	void deveLancarExcecaoQuandoClienteNaoExistir() {

		UUID idInexistente = UUID.randomUUID();

		ClienteNaoEncontradoException exception = assertThrows(ClienteNaoEncontradoException.class,
				() -> servico.obterPorId(idInexistente));

		assertEquals("Cliente não encontrado para o identificador: " + idInexistente, exception.getMessage());

	}

	@Test
	void naoDeveObterClienteComIdNulo() {
		assertThrows(IllegalArgumentException.class, () -> servico.obterPorId(null));
	}

}
