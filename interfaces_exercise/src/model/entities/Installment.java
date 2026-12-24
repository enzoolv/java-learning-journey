package model.entities;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public final class Installment extends Contract {
	
	private LocalDate Date;
	private Double amount;
	
	private static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public Installment(LocalDate Date, Double amount) {
		this.Date = Date;
		this.amount = amount;
	}
	
	public LocalDate getDueDate() {
		return Date;
	}
	public Double getAmount() {
		return amount;
	}

	@Override
	public String toString() {
		return Date.format(fmt) + " - " + String.format("%.2f", amount) ;
	}
	
	
}
