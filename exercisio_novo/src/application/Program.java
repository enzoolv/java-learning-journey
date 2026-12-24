
package application;

import java.util.Locale;
import java.util.Scanner;

import model.entities.Account;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Enter account number: ");
			int number = sc.nextInt();

			sc.nextLine();

			System.out.print("Enter account holder: ");
			String holder = sc.nextLine();

			System.out.print("Enter initial balance: ");
			double balance = sc.nextDouble();

			System.out.print("Enter withdraw limit: ");
			double withdrawLimit = sc.nextDouble();

			Account account = new Account(number, holder, balance, withdrawLimit);

			System.out.println();

			System.out.println("Account data:");
			System.out.println(account);

			System.out.println();

			System.out.print("Enter amount for withdraw: ");
			double amount = sc.nextDouble();

			account.withdraw(amount);

			System.out.printf("New balance: $ %.2f%n", account.getBalance());

		} catch (IllegalArgumentException e) {

			System.out.println("Withdraw error: " + e.getMessage());

		}

		sc.close();
	}
}
