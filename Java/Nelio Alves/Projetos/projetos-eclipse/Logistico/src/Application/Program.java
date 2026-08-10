package Application;

import java.util.Date;

import entities.Fornecedor;
import entities.ItemDaNota;
import entities.LoteProduto;
import entities.NotaFiscal;
import entities.Produto;
import entities.enums.ComposicaoProduto;

public class Program {

	public static void main(String[] args) {

		Fornecedor f1 = new Fornecedor("LQFEx");

		NotaFiscal nf1 = new NotaFiscal("001", new Date(), f1);

		Produto p1 = new Produto("Dexametasona", ComposicaoProduto.BISNAGA);
		LoteProduto lt1 = new LoteProduto(p1, "2103005", new Date(), new Date());

		nf1.adicionarItem(new ItemDaNota(lt1, nf1, 2.5, 200));

		Produto p2 = new Produto("Miconazol", ComposicaoProduto.BISNAGA);
		LoteProduto lt2 = new LoteProduto(p2, "2110636", new Date(), new Date());

		nf1.adicionarItem(new ItemDaNota(lt2, nf1, 3.25, 195));

		Produto p3 = new Produto("Neomicina + Bacitracina", ComposicaoProduto.BISNAGA);
		LoteProduto lt3 = new LoteProduto(p3, "2111640", new Date(), new Date());

		nf1.adicionarItem(new ItemDaNota(lt3, nf1, 3.23, 194));

		System.out.println(nf1);
		
	}

}
