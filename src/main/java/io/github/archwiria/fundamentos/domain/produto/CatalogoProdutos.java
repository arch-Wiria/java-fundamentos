package io.github.archwiria.fundamentos.domain.produto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CatalogoProdutos {

	private final List<Produto> produtos;

	public CatalogoProdutos() {
		this.produtos = new ArrayList<>();
	}

	public void adicionar(Produto produto) {

		if (produto == null) {
			throw new IllegalArgumentException("O produto não pode ser nulo");
		}

		boolean produtoJaExiste = produtos.stream()
				.anyMatch(produtoCadastrado -> produtoCadastrado.getNome().equalsIgnoreCase(produto.getNome()));

		if (produtoJaExiste) {
			throw new IllegalArgumentException("Já existe o nome " + produto.getNome() + " cadastrado como Produto.");
		}

		produtos.add(produto);
	}

	public Optional<Produto> buscarPorNome(String nome) {

		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O nome do Produto não pode ser Nulo ou vazio.");
		}

		String nomeTratado = nome.trim();

		return produtos.stream().filter(produtoCadastrado -> 
		produtoCadastrado.getNome().equalsIgnoreCase(nomeTratado)).findFirst();

	}

	public void listarTodos() {

		if (produtos.isEmpty()) {
			System.out.println("O catálogo está vazio.");
		}
		produtos.forEach(Produto::exibirInformacoes);
	}

	public int quantidadeDeProdutos() {

		return produtos.size();

	}

	public BigDecimal calcularValorTotalCatalogo() {
		BigDecimal total = BigDecimal.ZERO;

		return produtos.stream()
				.map(Produto::calcularValorEmEstoque)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
	}

}
