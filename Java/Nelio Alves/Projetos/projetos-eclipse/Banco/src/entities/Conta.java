package entities;

public class Conta {

	private String numeroDaConta;
	private String nomeDoTitular;
	private double saldo;

	public Conta(String numeroDaConta, String nomeDoTitular) {
		this.numeroDaConta = numeroDaConta;
		this.nomeDoTitular = nomeDoTitular;
	}

	public Conta(String numeroDaConta, String nomeDoTitular, double saldo) {
		this.numeroDaConta = numeroDaConta;
		this.nomeDoTitular = nomeDoTitular;
		depositar(saldo);
	}

	public String getNumeroDaConta() {
		return numeroDaConta;
	}

	public String getNomeDoTitular() {
		return nomeDoTitular;
	}

	public void setNomeDoTitular(String nomeDoTitular) {
		this.nomeDoTitular = nomeDoTitular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void depositar(double saldo) {
		this.saldo += saldo;
	}

	public void sacar(double saldo) {
		this.saldo = (this.saldo - saldo) - 5.00;
	}

	public String toString() {
		return "Número da conta: " + numeroDaConta + "\nNome do Títular: " + nomeDoTitular + "\nSaldo em conta: "
				+ String.format("%.2f", saldo);
	}

}
