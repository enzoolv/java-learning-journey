package application;

import java.util.Scanner;
import java.util.Locale;
import entities.Rectangle;

public class Program {
	
	
	public static void main(String [] args) {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		Rectangle rectangle = new Rectangle();
		
		System.out.println("Enter rectangle Width");
		
		rectangle.width = sc.nextDouble();
		System.out.println("Enter rectangle height ");
		rectangle.height = sc.nextDouble();
		
		System.out.println(rectangle.toString());
		
		
		sc.close();
	}
}
