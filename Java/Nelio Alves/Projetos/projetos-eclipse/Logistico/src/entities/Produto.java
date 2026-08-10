package entities;

import entities.enums.ComposicaoProduto;

public class Produto {

	private String descricaoProduto;

	private ComposicaoProduto composicaoProduto;

	public Produto() {
		super();
	}

	public Produto(String descricaoProduto, ComposicaoProduto composicaoProduto) {
		super();
		this.descricaoProduto = descricaoProduto;
		this.composicaoProduto = composicaoProduto;
	}

	public String getDescricaoProduto() {
		return descricaoProduto;
	}

	public void setDescricaoProduto(String descricaoProduto) {
		this.descricaoProduto = descricaoProduto;
	}

	public ComposicaoProduto getComposicaoProduto() {
		return composicaoProduto;
	}

	public void setComposicaoProduto(ComposicaoProduto composicaoProduto) {
		this.composicaoProduto = composicaoProduto;
	}

}
