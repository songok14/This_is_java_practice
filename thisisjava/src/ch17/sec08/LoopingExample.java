package ch17.sec08;

import java.util.Arrays;

public class LoopingExample {

	public static void main(String[] args) {
		int[] intArr = new int[50];
		for (int i = 1; i <= 50; i++) {
			intArr[i - 1] = i;
		}

		int total = Arrays.stream(intArr).filter(i -> i % 2 == 0).peek(n -> {
			if (n % 10 == 0) {
				System.out.println(n);
			} else if (n != 50) {
				System.out.print(n + "\t");
			} else {
				System.out.println(n);
			}
		}).sum();
		System.out.println("합계: " + total);

	}

}
