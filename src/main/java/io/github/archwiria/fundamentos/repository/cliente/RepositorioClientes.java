package io.github.archwiria.fundamentos.repository.cliente;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.cliente.Email;

public interface RepositorioClientes {

	void salvar(Cliente cliente);

	Optional<Cliente> buscarPorId(UUID id);

	Optional<Cliente> buscarPorEmail(Email email);

	List<Cliente> listarTodos();

	int quantidade();

}
