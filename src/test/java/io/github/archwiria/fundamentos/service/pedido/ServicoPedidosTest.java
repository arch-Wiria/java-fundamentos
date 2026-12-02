package io.github.archwiria.fundamentos.service.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.pedido.Pedido;
import io.github.archwiria.fundamentos.domain.pedido.StatusPedido;
import io.github.archwiria.fundamentos.repository.cliente.RepositorioClientesEmMemoria;
import io.github.archwiria.fundamentos.service.cliente.ClienteNaoEncontradoException;
import io.github.archwiria.fundamentos.service.cliente.ServicoClientes;

class ServicoPedidosTest {

	private ServicoClientes servicoClientes;
	private ServicoPedidos servicoPedidos;

	@BeforeEach
	void preparar() {
		servicoClientes = new ServicoClientes(new RepositorioClientesEmMemoria());

		servicoPedidos = new ServicoPedidos(servicoClientes);
	}

	@Test
	void deveAbrirPedidoParaClienteCadastrado() {
		Cliente cliente = servicoClientes.cadastrar("Maria", "maria@email.com");

		Pedido pedido = servicoPedidos.abrirPedido(cliente.getId());

		assertSame(cliente, pedido.getCliente());
		assertEquals(StatusPedido.ABERTO, pedido.getStatus());
		assertEquals(0, pedido.quantidadeDeItens());
		assertEquals(BigDecimal.ZERO, pedido.calcularTotal());

	}

	@Test
	void naoDeveAbrirPedidoParaClienteInexistente() {
		UUID clienteId = UUID.randomUUID();

		assertThrows(ClienteNaoEncontradoException.class, () -> servicoPedidos.abrirPedido(clienteId));
	}

	@Test
	void naoDeveAbrirPedidoComIdentificadorNulo() {

		assertThrows(IllegalArgumentException.class, () -> servicoPedidos.abrirPedido(null));
	}

	@Test
	void naoDeveCriarServicoSemSericoClientes() {

		assertThrows(IllegalArgumentException.class, () -> new ServicoPedidos(null));

	}

	@Test
	void deveAbrirPedidosDistintosParaMesmoCliente() {

		Cliente cliente = servicoClientes.cadastrar("Maria", "maria@email.com");

		Pedido primeiro = servicoPedidos.abrirPedido(cliente.getId());
		Pedido segundo = servicoPedidos.abrirPedido(cliente.getId());

		assertNotSame(primeiro, segundo);
		assertSame(cliente, primeiro.getCliente());
		assertSame(cliente, segundo.getCliente());

	}
}
