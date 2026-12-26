package model.entities;

import java.time.LocalDate;

import model.enums.PaymentStatus;

public abstract class Payment {
	
	private int id;
	private double amount ;
	private LocalDate paymentDate;
	private PaymentStatus status;
	
	public Payment() {}
	
	public Payment(int id, double amount, LocalDate paymentDate, PaymentStatus status) {
		this.id = id;
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.status = status;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		this.paymentDate = paymentDate;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public double getAmount() {
		return amount;
	}
	
	
	
}
