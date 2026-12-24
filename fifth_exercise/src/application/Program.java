package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;

public class Program {

	public static void Main(String[] args) {
		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your account number:\n");
		int id = sc.nextInt();
		System.out.println("Enter your account holder:\n");
		String name = sc.next();

		Account account = new Account(id, name);

		System.out.println("Is there na initial deposit (y/n)?");
		String option = sc.next();
		
		if (option.equalsIgnoreCase("y")) {
			System.out.println("Enter initial deposit initial:\t ");
			double balance = sc.nextDouble();
			account.addBalance(balance);
			System.out.println("Account data:\n");
			System.out.println(account);
			
		} else {
			System.out.println(account);
		}
		
		System.out.println("Are you want to deposit (y/n)");
		String option1 = sc.next();
		
		if (option1.equalsIgnoreCase("y")) {
			System.out.println("Enter a deposit value: \t ");
			double balance = sc.nextDouble();
			account.addBalance(balance);
			System.out.println("Update data:\n");
			account.toString();
			
		} else {
			System.out.println(account);
		}
		
		System.out.println("Are you want to withdraw (y/n)");
		String option2 = sc.next();
		
		if (option2.equalsIgnoreCase("y")) {
			System.out.println("Enter withdraw value:\t ");
			double withdraw = sc.nextDouble();
			account.withdrawBalance(withdraw);
			System.out.println("Update data:\n");
			System.out.println(account);;
			
		} else {
			System.out.println(account);
		}
		

		sc.close();
	}

}
