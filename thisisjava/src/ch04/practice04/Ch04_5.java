package ch04.practice04;

public class Ch04_5 {

	public static void main(String[] args) {
		for (int x = 1; x <= 10; x++) {
			for (int y = 1; y <= 10; y++) {
				int sum = 4 * x + 5 * y;
				if (sum == 60) {
					System.out.print("("+x + ", " + y + ")\t");
				}
			}
		}
	}

}
