package entities;

import java.util.ArrayList;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {
	
	private int id;
	private Client client;
	private List<OrderItem> items;
	private OrderStatus status;
	
	public Order() {}
	
	public Order(int id, Client client, OrderStatus status) {
		super();
		this.id = id;
		this.client = client;
		this.items = new ArrayList<>();
		this.status = status;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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

	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	
	public void addItem(OrderItem item ) {
		items.add(item);
	}
	
	public void removeItem(OrderItem item) {
		items.remove(item);
	}
	
	public double total() {
		double sum = 0;
		
		for(OrderItem item : items) {
			sum += item.subTotal(); 
		}
		return sum;
	}
	
	
	
	
	
}
