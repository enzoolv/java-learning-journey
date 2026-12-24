package application;

import java.util.Locale;
import java.util.Scanner;

import util.Calculator;

public class Program {

	public static void main(String[] args) {
	
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your radius:\n");
		double radius = sc.nextDouble();
		
		double a = Calculator.calcCircunference(radius);
		double b = Calculator.calcVolSphere(radius);
		
		System.out.printf("Circunference: %.2f%n", a);
		System.out.printf("Volume Sphere: %.2f%n", b);
		
		
		
		sc.close();
	}
	
	
}
