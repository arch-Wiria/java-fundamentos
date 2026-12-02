package io.github.archwiria.fundamentos.service.cliente;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.cliente.Email;
import io.github.archwiria.fundamentos.repository.cliente.RepositorioClientes;

public class ServicoClientes {

	private final RepositorioClientes repositorio;

	public ServicoClientes(RepositorioClientes repositorio) {

		if (repositorio == null) {
			throw new IllegalArgumentException("O repositório de clietens não pode ser nulo.");
		}
		this.repositorio = repositorio;

	}

	public Cliente cadastrar(String nome, String email) {
		Cliente cliente = new Cliente(nome, email);

		repositorio.salvar(cliente);

		return cliente;
	}

	public Optional<Cliente> buscarPorId(UUID id) {

		return repositorio.buscarPorId(id);

	}

	public Cliente obterPorId(UUID id) {

		return buscarPorId(id).orElseThrow(() -> new ClienteNaoEncontradoException(id));
	}

	public Optional<Cliente> buscarPorEmail(String email) {
		Email emailTratado = new Email(email);

		return repositorio.buscarPorEmail(emailTratado);

	}

	public List<Cliente> listarTodos() {
		return repositorio.listarTodos();
	}

	public int quantidadeDeClientes() {
		return repositorio.quantidade();
	}

}