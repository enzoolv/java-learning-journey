package model.entities;

import java.time.LocalDate;

import model.enums.PaymentStatus;

public final class PixPayment extends Payment{
	
	private String transactionId;

	public PixPayment() {}
	

	public PixPayment(int id, double amount, LocalDate paymentDate, PaymentStatus status, String transactionId) {
		super(id, amount, paymentDate, status);
		this.transactionId = transactionId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	
}
