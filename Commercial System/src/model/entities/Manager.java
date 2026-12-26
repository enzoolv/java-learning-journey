package model.entities;

import java.time.LocalDate;

public final class Manager extends Employee{
	
	private double commission;
	
	public Manager() {}

	public Manager(int id, String name, String email, double salary, LocalDate hireDate, double commission) {
		super(id, name, email, salary, hireDate);
		this.commission = commission;
	}

	public double getCommission() {
		return commission;
	}
	
}
