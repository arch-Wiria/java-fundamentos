package io.github.archwiria.fundamentos.app;

import java.math.BigDecimal;
import java.util.Optional;

import io.github.archwiria.fundamentos.domain.cliente.Cliente;
import io.github.archwiria.fundamentos.domain.pedido.Pedido;
import io.github.archwiria.fundamentos.domain.produto.CatalogoProdutos;
import io.github.archwiria.fundamentos.domain.produto.Produto;

public class Main {

	public static void main(String[] args) {
		Produto teclado = new Produto("Teclado", new BigDecimal("250.00"), 10);

		Produto mouse = new Produto("Mouse", new BigDecimal("100.00"), 20);

		CatalogoProdutos catalogo = new CatalogoProdutos();

		catalogo.adicionar(teclado);
		catalogo.adicionar(mouse);

		System.out.println("=== CATÁLOGO ===");
		catalogo.listarTodos();

		Optional<Produto> produtoEncontrado = catalogo.buscarPorNome("Mouse");

		produtoEncontrado.ifPresent(produto -> {
			System.out.println("=== PRODUTO ENCONTRADO ===");
			produto.exibirInformacoes();
		});

		Cliente cliente = new Cliente("Willian", "willian@gmail.com");

		Pedido pedido = new Pedido(cliente);

		pedido.adicionarItem(teclado, 2);
		pedido.adicionarItem(mouse, 3);
		pedido.finalizar();

		System.out.println("=== PEDIDO ===");
		pedido.listarItens();

		System.out.println("Total: R$ " + pedido.calcularTotal().toPlainString());

		System.out.println("Status: " + pedido.getStatus());
	}
}