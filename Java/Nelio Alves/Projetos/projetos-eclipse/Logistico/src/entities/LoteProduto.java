package entities;

import java.util.Date;

public class LoteProduto {

	private Produto produto;

	private String codigoLote;
	private Date dataFabricao;
	private Date dataValidade;

	public LoteProduto() {
		super();
	}

	public LoteProduto(Produto produto, String codigoLote, Date dataFabricao, Date dataValidade) {
		super();
		this.produto = produto;
		this.codigoLote = codigoLote;
		this.dataFabricao = dataFabricao;
		this.dataValidade = dataValidade;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public String getCodigoLote() {
		return codigoLote;
	}

	public void setCodigoLote(String codigoLote) {
		this.codigoLote = codigoLote;
	}

	public Date getDataFabricao() {
		return dataFabricao;
	}

	public void setDataFabricao(Date dataFabricao) {
		this.dataFabricao = dataFabricao;
	}

	public Date getDataValidade() {
		return dataValidade;
	}

	public void setDataValidade(Date dataValidade) {
		this.dataValidade = dataValidade;
	}

}
