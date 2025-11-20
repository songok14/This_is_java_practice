package ch06.sec08.exam04;

public class CalculatorExample {

	public static void main(String[] args) {
		Calculator cal = new Calculator();

		double result1 = cal.areaRectangle(10);
		double result2 = cal.areaRectangle(10, 20);

		System.out.println("result1: " + result1);
		System.out.println("result2: " + result2);
	}

}
