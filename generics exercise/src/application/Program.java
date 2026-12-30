package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Product;
import model.entities.Storage;

public class Program {

	public static void main(String[]args) {
		
		Scanner sc = new Scanner (System.in);
		Locale.setDefault(Locale.US);
		
		Storage<Product> list = new Storage<>();
		
		IO.println("How many Product do you want to be registered: \t ");
		int answer = sc.nextInt();
		
		for (int i = 0 ; i < answer ; i++) {
			IO.println("Enter the id: \t");
			int id = sc.nextInt();
			sc.nextLine();
			
			IO.println("Enter the name: \t");
			String name = sc.nextLine();
			IO.println("Enter the price: \t");
			double price = sc.nextDouble();
			
			Product prod = new Product(id,name,price);
			list.add(prod);
		}
		for (Product prod : list.getItems()) {
		    IO.println(prod);
		}
		
		
		sc.close();
		
	}
}
