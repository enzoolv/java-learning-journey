package application;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalService;

public class Program {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		IO.println("Enter the contract data");
		IO.println("Number: /t");
		int number = sc.nextInt();
		IO.println("Date (dd/MM/yyyy): ");
		LocalDate date = LocalDate.parse(sc.next(),fmt);
		IO.println("Contract Value: ");
		double totalValue = sc.nextDouble();
		
		Contract obj = new Contract(number, date, totalValue);
		
		IO.println("Enter the Installment quantity: ");
		int n = sc.nextInt();
		
		ContractService s = new ContractService(new PaypalService());
		
		s.processContract(obj, n);
		
		IO.println("Installments: ");
		for (Installment  ints : obj.getInstallments() ) {
			IO.println(ints);
		}

		sc.close();
	}
}
