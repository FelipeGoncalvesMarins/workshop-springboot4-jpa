package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class NotaFiscal {

	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	private String codigo;
	private Date data;

	private Fornecedor fornecedor;

	private List<ItemDaNota> itensDaNota = new ArrayList<>();

	public NotaFiscal() {
		super();
	}

	public NotaFiscal(String codigo, Date data, Fornecedor fornecedor) {
		super();
		this.codigo = codigo;
		this.data = data;
		this.fornecedor = fornecedor;
	}

	public NotaFiscal(String codigo, Date data, Fornecedor fornecedor, List<ItemDaNota> itensDaNota) {
		super();
		this.codigo = codigo;
		this.data = data;
		this.fornecedor = fornecedor;
		this.itensDaNota = itensDaNota;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Fornecedor getFornecedor() {
		return fornecedor;
	}

	public void setFornecedor(Fornecedor fornecedor) {
		this.fornecedor = fornecedor;
	}

	public List<ItemDaNota> getItensDaNota() {
		return itensDaNota;
	}

	public void adicionarItem(ItemDaNota item) {
		itensDaNota.add(item);
	}

	public void adicionarItens(List<ItemDaNota> itens) {
		for (ItemDaNota it : itens) {
			itensDaNota.add(it);
		}
	}

	public void removerItem(ItemDaNota item) {
		itensDaNota.remove(item);
	}

	public void removerItens(List<ItemDaNota> itens) {
		for (ItemDaNota it : itens) {
			itensDaNota.remove(it);
		}
	}

	public Double valorTotalDaNota() {
		double sum = 0;

		for (ItemDaNota it : itensDaNota) {
			sum += it.valorTotalDoItem();
		}

		return sum;
	}

	@Override
	public String toString() {

		StringBuilder sb = new StringBuilder();

		sb.append("Nota Fiscal: " + codigo + ", de " + sdf.format(data) + ", do Forncedor: " + fornecedor.getNome()+"\n");
		sb.append("Itens da nota:\n");

		for (ItemDaNota it : itensDaNota) {
			sb.append("Produto: " + it.getLote().getProduto().getDescricaoProduto() + ", Composição: "
					+ it.getLote().getProduto().getComposicaoProduto().toString() + "\n");
			sb.append("Lote: " + it.getLote().getCodigoLote() + ",\nData de Fabricação: "
					+ sdf.format(it.getLote().getDataFabricao()) + ", Data de Validade: "
					+ sdf.format(it.getLote().getDataValidade()) + "\n");
			sb.append("Valor unitário: " + it.getValorUnitario() + ", Quantidade: " + it.getQuantidade()
					+ ", Valor total: " + it.valorTotalDoItem()+"\n");
		}

		sb.append("Valor total da Nota Fiscal: " + valorTotalDaNota());

		return sb.toString();
	}

}
