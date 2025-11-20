package ch16.practice.exma07;

public class Example {
	private static int[] scores = { 10, 50, 3 };

	public static int maxOrMin(Operator operator) {
		int result = scores[0];

		for (int score : scores) {
			result = operator.apply(result, score);
		}

		return result;
	}

	public static void main(String[] args) {
		int max = maxOrMin((x, y) -> {
			int result;
			if (x > y) {
				result = x;
			} else {
				result = y;
			}
			return result;
		});
		System.out.println("최대값: " + max);

		int min = maxOrMin((x, y) -> {
			int result;
			if (x < y) {
				result = x;
			} else {
				result = y;
			}
			return result;
		});
		System.out.println("최소값: " + min);
	}
}
