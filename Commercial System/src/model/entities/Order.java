package model.entities;

import java.time.LocalDate;
import java.util.List;

import model.enums.OrderStatus;

public class Order {

	private int id;
	private Client client;
	private List<OrderItem> items;
	private LocalDate orderDate;
	private OrderStatus status;
	
	public Order(){}
	
	public Order(int id, Client client, List<OrderItem> items, LocalDate orderDate, OrderStatus status) {
		super();
		this.id = id;
		this.client = client;
		this.items = items;
		this.orderDate = orderDate;
		this.status = status;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}
	
	
	
}
