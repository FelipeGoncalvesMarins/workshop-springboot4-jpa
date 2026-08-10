package entities;

public class ItemDaNota {

	private LoteProduto lote;

	private NotaFiscal notaFiscal;

	private Double valorUnitario;
	private Integer quantidade;

	public ItemDaNota() {
		super();
	}

	public ItemDaNota(LoteProduto lote, NotaFiscal notaFiscal, Double valorUnitario, Integer quantidade) {
		super();
		this.lote = lote;
		this.notaFiscal = notaFiscal;
		this.valorUnitario = valorUnitario;
		this.quantidade = quantidade;
	}

	public LoteProduto getLote() {
		return lote;
	}

	public void setLote(LoteProduto lote) {
		this.lote = lote;
	}

	public NotaFiscal getNotaFiscal() {
		return notaFiscal;
	}

	public void setNotaFiscal(NotaFiscal notaFiscal) {
		this.notaFiscal = notaFiscal;
	}

	public Double getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(Double valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public Double valorTotalDoItem() {
		return valorUnitario * quantidade;
	}

}
