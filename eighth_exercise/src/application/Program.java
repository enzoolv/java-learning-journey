package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourceEmployee;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
	
		List<Employee> e = new ArrayList<>();
		
		IO.println("Enter how many employees do you have: \t");
		int f = sc.nextInt();
		
		for(int x = 0 ; x<f; x++) {
			IO.println();
			System.out.printf("Employee #"+(x+1)+" data:" );
			IO.println();
			IO.println("OutSource (y/n): \t");
			String option = sc.next();
			IO.println("Enter the employee name : \n");
			String name = sc.nextLine();
			IO.println("How many hour the employee works: \n");
			int hours = sc.nextInt();
			IO.println("What's the value per hour the employee works:");
			double vph = sc.nextDouble();
			if (option.equalsIgnoreCase("y")) {
			
				IO.println("Enter the additionalCharge: \t");
				double adc = sc.nextDouble();
				
				Employee emp = new OutsourceEmployee(name,hours,vph,adc);
				e.add(emp);
				
			}
			else {
				Employee emp = new Employee(name,hours,vph);
				e.add(emp);
			}
		}
		IO.println();
		IO.println("PAYMENTS: ");
		for(Employee em : e) {
			
			System.out.printf(em.getName()+  " - " + "$ "+ String.format("%.2f", em.payment())) ;
			
		}
		
		
		
		sc.close();
		
	}
}
