package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Aluno;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Aluno a = new Aluno();
		
		IO.print("Nome do Aluno: ");
		a.nome = sc.next();
		
		IO.print("Nota do 1º trimestre: ");
		a.notaTrimestre1 = sc.nextDouble();

		IO.print("Nota do 2º trimestre: ");
		a.notaTrimestre2 = sc.nextDouble();
		
		IO.print("Nota do 3º trimestre: ");
		a.notaTrimestre3 = sc.nextDouble();
		
		IO.print(a);
		
		sc.close();

	}

}
