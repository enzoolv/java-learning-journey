package model.entities;

import java.time.LocalDate;

import model.enums.DeliveryStatus;

public class Delivery {
	
	private int id;
	private Order order; 
	private LocalDate shippingDate;
	private LocalDate estimatedDelivery;
	private DeliveryStatus status;
	
	public Delivery() {}
	
	public Delivery(int id, Order order, LocalDate shippingDate, LocalDate estimatedDelivery, DeliveryStatus status) {
		this.id = id;
		this.order = order;
		this.shippingDate = shippingDate;
		this.estimatedDelivery = estimatedDelivery;
		this.status = status;
	}
	public int getId() {
		return id;
	}
	public Order getOrder() {
		return order;
	}
	public LocalDate getShippingDate() {
		return shippingDate;
	}
	public LocalDate getEstimatedDelivery() {
		return estimatedDelivery;
	}
	public DeliveryStatus getStatus() {
		return status;
	}
	
	
}
