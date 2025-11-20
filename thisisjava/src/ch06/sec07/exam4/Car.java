package ch06.sec07.exam4;

public class Car {
	String company = "현대자동차";
	String model;
	String color;
	int maxSpeed;

	Car() {
		this("자가용", "흰색", 250);
	}

	Car(String model) {
//		this.model = model;
		this(model, "흰색", 250);
	}

	Car(String model, String color) {
//		this.model = model;
//		this.color = color;
		this(model, color, 250);
	}

	Car(String model, String color, int maxSpeed) {
		this.model = model;
		this.color = color;
		this.maxSpeed = maxSpeed;
	}

}
