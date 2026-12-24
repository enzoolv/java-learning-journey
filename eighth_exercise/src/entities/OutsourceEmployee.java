package entities;

public final class OutsourceEmployee extends Employee {
	
	private double additionalCharge;

	public OutsourceEmployee(String name, Integer hours, Double valuePerHour, double additionalCharge) {
		super(name, hours, valuePerHour);
		this.additionalCharge = additionalCharge;
	}

	public double getAdditionalCharge() {
		return additionalCharge;
	}

	@Override
	public Double payment() {
		return super.payment() + additionalCharge * 1.10;
		
	}
	
	
}
