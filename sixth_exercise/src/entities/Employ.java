package entities;

public class Employ {
	
	private	int	id;
	private	String	name;
	private	double	salary;
	
	public Employ(Integer id,String name, Double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public int getId() {
		return id;
	}
	
	public double increase(double porcent) {
		double decimal = (porcent / 100);
		salary = (decimal + 1) * salary;
		return salary;
	}
	public String toString() {
	    return id + ", " + name + ", " + String.format("%.2f", salary);
	}
}
