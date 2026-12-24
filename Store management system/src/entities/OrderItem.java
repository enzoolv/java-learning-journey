package entities;

public class OrderItem {
	
	private Product product;
	private int quantity;
	private double price;
	
	public OrderItem() {}
	
	public OrderItem(Product product, int quantity, double price) {
		super();
		this.product = product;
		this.quantity = quantity;
		this.price = price;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getPrice() {
		return price;
	}
	
	public double subTotal() {
		return quantity * price;
	}

	@Override
	public String toString() {
		return "OrderItem [product=" + product + ", quantity=" + quantity + ", price=" + price + ", subTotal()="
				+ subTotal() + "]";
	}
	
	
	
}
