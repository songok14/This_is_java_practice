package ch03.sec04;

public class AccuracyExample {

	public static void main(String[] args) {
		int apple = 1;
		double pieceUnit = 0.1;
		int number = 7;

		double result = apple - (pieceUnit * number);
		System.out.println("사과 1개에서 남은 양: " + result);

		int pear = 1;
		int totalPieces = pear * 10;
		int result2 = totalPieces - number;
		System.out.println("배 1개에서 남은 양: " + result2 / 10.0);

	}

}
