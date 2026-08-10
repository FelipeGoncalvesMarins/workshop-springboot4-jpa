package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Conta;

public class Main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		IO.println("Criar Conta Banacária");

		IO.print("Número da conta: ");
		String numeroConta = sc.next();

		IO.print("Titular da Conta: ");
		String nomeDoTitular = sc.next();

		IO.print("Deseja fazer depósito inicial? s/n: ");
		char dn = sc.next().charAt(0);

		Conta c;

		if (dn == 's') {
			IO.print("Quantidade do depósito: ");
			double deposito = sc.nextDouble();
			c = new Conta(numeroConta, nomeDoTitular, deposito);
		} else {
			c = new Conta(numeroConta, nomeDoTitular);
		}

		IO.println(c);
		IO.print("Depósitar $: ");
		c.depositar(sc.nextDouble());
		IO.println();
		IO.println(c);
		IO.print("Sacar $: ");
		c.sacar(sc.nextDouble());
		IO.println();
		IO.println(c);

		sc.close();

	}

}
