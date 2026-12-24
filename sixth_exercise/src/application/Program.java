package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employ;

public class Program {

	public static void main(String [] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Employ> employees = new ArrayList<>(); 
		
		System.out.println("How many employees do you have?");
		
		int n = sc.nextInt();
		
		for (int i=0; i<n; i++) {
			
			System.out.println("Enter the employer ID:\t");
			int id = sc.nextInt();
			
			System.out.println("Enter the employer name: \t");
			String name = sc.next();
			
			System.out.println("Enter the employer salary: \t");
			
			double salary = sc.nextDouble();
			
			
			Employ employ = new Employ(id, name, salary);
		}
		System.out.println("\nList of employees:");

		for (Employ emp : employees) {
		    System.out.println(emp);
		}
		
		System.out.println("Do you want to insert a increase in the employer salary? (y/n)");
		
		String option = sc.next();
		
		if(option.equalsIgnoreCase("y")) {
			System.out.println("Enter the employ Id: \t");
			int tempId = sc.nextInt();
			
			for(Employ emp : employees) {
				if (emp.getId() == tempId) {
					System.out.println("Enter the percentage: ");
		            double percentage = sc.nextDouble();

		            emp.increase(percentage);
				}
			}

			
		}else if(option.equalsIgnoreCase("n")) {
			System.out.println("nothing happing");
		}else {
			System.out.println("Incompatibility letter");
		}
		
		
		
		sc.close();
	}
}
