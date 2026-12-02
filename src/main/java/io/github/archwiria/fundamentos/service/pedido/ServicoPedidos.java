package io.github.archwiria.fundamentos.service.pedido;

import java.util.UUID;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.pedido.Pedido;
import io.github.archwiria.fundamentos.service.cliente.ServicoClientes;

public class ServicoPedidos {

	private final ServicoClientes servicoClientes;

	public ServicoPedidos(ServicoClientes servicoClientes) {
		if (servicoClientes == null) {
			throw new IllegalArgumentException("O serviço de clientes não pode ser nulo.");
		}
		this.servicoClientes = servicoClientes;
	}

	public Pedido abrirPedido(UUID clienteId) {

		Cliente cliente = servicoClientes.obterPorId(clienteId);

		return new Pedido(cliente);

	}

}
