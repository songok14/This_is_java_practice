package ch05.practice05;

public class Ch05_07 {

	public static void main(String[] args) {
		int[] array = { 1, 5, 3, 8, 2 };
		int max = 0;
		;

		for (int i = 0; i < array.length; i++) {
			if (max < array[i]) {
				max = array[i];
			}
		}
		
		System.out.println("array의 최대값: " + max);
	}

}
