package model.entities;

import java.time.LocalDate;

import model.enums.PaymentStatus;

public final class CreditCardPayment extends Payment{
	
	private String cardHolder;
	private int intstallments;
	
	public CreditCardPayment() {}
	
	public CreditCardPayment(int id, double amount, LocalDate paymentDate, PaymentStatus status, String cardHolder,
			int intstallments) {
		super(id, amount, paymentDate, status);
		this.cardHolder = cardHolder;
		this.intstallments = intstallments;
	}

	public String getCardHolder() {
		return cardHolder;
	}

	public int getIntstallments() {
		return intstallments;
	}
	
	
	
	
}
