package ch12.sec07;

import java.util.Arrays;
import java.util.Random;

public class RandomExample {

	public static void main(String[] args) {
		int[][] selectNumber = new int[5][6];
		Random random = new Random();

		for (int i = 0; i < selectNumber.length; i++) {
			for (int j = 0; j < selectNumber[i].length; j++) {
				selectNumber[i][j] = random.nextInt(45) + 1;
			}
			Arrays.sort(selectNumber[i]);
			System.out.println((i+1) + "번: " + Arrays.toString(selectNumber[i]));
		}
	}

}
