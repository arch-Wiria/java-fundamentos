package io.github.archwiria.fundamentos.service.cliente;

import java.util.UUID;

public class ClienteNaoEncontradoException extends RuntimeException {

	public ClienteNaoEncontradoException(UUID id) {
		super("Cliente não encontrado para o identificador: " + id);
	}

}
