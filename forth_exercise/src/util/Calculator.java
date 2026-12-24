package util;

public class Calculator {

	public static final double PI = 3.14;
	
	public static double calcCircunference(double radius) {
		return 2.0 * PI * radius;
	}
	
	public static double calcVolSphere(double radius) {
		return 4 * PI * Math.pow(radius, 3) / 3.0;
	}
	

}
