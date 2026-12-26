package model.entities;

public class Product {
	
	private int id;
	private String name;
	private double price;
	private int stock;
	
	public Product() {}
	
	public Product(int id, String name, double price, int stock) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public double getPrice() {
		return price;
	}

	public int getStock() {
		return stock;
	}
	
	
	
}
