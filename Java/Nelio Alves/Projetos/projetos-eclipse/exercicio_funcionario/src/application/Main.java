package application;

import java.util.Locale;
import java.util.Scanner;

import entidades.Funcionario;

public class Main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Funcionario f = new Funcionario();
		
		IO.print("Name: ");
		f.nome = sc.next();
		
		IO.print("Gross salary: ");
		f.grossSalary = sc.nextDouble();
		
		IO.print("Tax: ");
		f.taxa = sc.nextDouble();
		
		IO.println();
		
		IO.println("Funcionário: " + f);
		
		IO.println();
		
		IO.print("Qual aumento de salário em porcentagem: ");
		f.aumentarSalario(sc.nextDouble());
		
		IO.println();
		
		IO.println("Dados atualizados: " + f);
		
		sc.close();
	}

}
