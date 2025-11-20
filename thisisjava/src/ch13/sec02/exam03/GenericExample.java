package ch13.sec02.exam03;

public class GenericExample {

	public static void main(String[] args) {
		Box<String> box1 = new Box<>();
		Box<String> box2 = new Box<>();

		box1.content = "100";
		box2.content = "100";

		boolean result1 = box1.compare(box2);
		System.out.println("result1: " + result1);
	}

}
