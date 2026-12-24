package entities;

public class Account {
	private int id;
	public String name;
	private double balance;
	
	public Account (int id ,String name) {
		this.id = id;
		this.name = name;
		this.balance= 0;
		
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void addBalance(double balance) {
		this.balance += balance;
	}
	public void withdrawBalance(double balance) {
		this.balance -= (balance + 5.00);
	}
	public String toString() {
		return 
				"Account: "+
				id
				+", Holder: "
				+
				name
				+
				", Balance: $ "
				+
				balance;
	}
	
}
