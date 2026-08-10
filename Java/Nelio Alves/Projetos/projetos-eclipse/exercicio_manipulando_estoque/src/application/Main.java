package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Product p = new Product();
		
		IO.println("Enter product data:");
		IO.print("Name: ");
		p.setName(sc.next());
		
		IO.print("Price: ");
		p.setPrice(sc.nextDouble());
		
		IO.print("Quantity in stock: ");
		p.addProducts(sc.nextInt());
				
		System.out.println("Products data: " + p);
		
		IO.println("Enter the number of products to be added in stock: ");
		p.addProducts(sc.nextInt());

		System.out.println("Update data: " + p);
		
		IO.println("Enter the number of products to be removed from stock: ");
		p.removeProducts(sc.nextInt());

		System.out.println("Update data: " + p);
		
		sc.close();

	}

}
