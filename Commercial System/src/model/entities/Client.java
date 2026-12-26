package model.entities;

public final class Client extends Person{
	private String phone;
	private String adress;
	

	public Client() {}
	
	public Client(int id, String name, String email, String phone, String adress) {
		super(id, name, email);
		this.phone = phone;
		this.adress = adress;
	}
	
	public String getPhone() {
		return phone;
	}
	public String getAdress() {
		return adress;
	}
	
	
	
}
