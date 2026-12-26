package model.entities;

import java.time.LocalDate;

public class Employee extends Person{
	
	private double salary;
	private LocalDate hireDate;
	
	public Employee() {}
	
	public Employee(int id, String name, String email, double salary, LocalDate hireDate) {
		super(id, name, email);
		this.salary = salary;
		this.hireDate = hireDate;
	}

	public double getSalary() {
		return salary;
	}

	public LocalDate getHireDate() {
		return hireDate;
	}
	
	
	
	
}
