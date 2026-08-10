package app;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {

		SimpleDateFormat sdfClient = new SimpleDateFormat("dd/MM/yyyy");

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter client data:");

		System.out.print("Name: ");
		String clientName = sc.nextLine();

		System.out.print("Email: ");
		String clientEmail = sc.nextLine();

		System.out.print("Birth date (DD/MM/YYYY): ");
		Date clientBirthDate = sdfClient.parse(sc.nextLine());

		Client client = new Client(clientName, clientEmail, clientBirthDate);

		System.out.println("Enter Order data:");
		System.out.print("status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());

		Order order = new Order(new Date(), status, client);

		System.out.print("How many items to this order?: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			
			System.out.println("Enter #" + i + " item data:");

			System.out.print("Product name: ");
			String productName = sc.next();

			System.out.print("Product price: ");
			Double productPrice = sc.nextDouble();

			System.out.print("Quantity: ");
			Integer productQuantity = sc.nextInt();

			Product product = new Product(productName, productPrice);

			order.addItem(new OrderItem(productQuantity, productPrice, product));

		}

		System.out.println();

		System.out.println("ORDER SUMMARY:");
		System.out.println(order);

		sc.close();

	}

}
