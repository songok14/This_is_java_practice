package ch04.practice04;

public class Ch04_2 {

	public static void main(String[] args) {
//		문제 2.
		String grade = "B";
		int score1 = switch (grade) {
		case "A" -> 100;
		case "B" -> {
			int result = 100 - 20;
			yield result;
		}
		default -> 60;
		};

		System.out.println("score1: " + score1);

//		int score2 = 0;
//		switch (grade) {
//		case "A" -> score2 = 100;
//		case "B" -> score2 = 80;
//		default -> score2 = 60;
//		}
//
//		System.out.println("score2: " + score2);


	}

}
