package ch05.practice05;

public class Ch05_08 {

	public static void main(String[] args) {
		int[][] arr = { { 95, 86 }, { 83, 92, 96 }, { 78, 83, 93, 87, 88 } };
		int totalSum = 0, totalNum = 0;
		double totalAvg = 0;

		for (int i = 0; i < arr.length; i++) {
			totalNum += arr[i].length;
			for (int j = 0; j < arr[i].length; j++) {
				totalSum += arr[i][j];
			}
		}
		totalAvg = (double) totalSum / totalNum;
		System.out.println("총합: " + totalSum);
		System.out.println("평균: " + totalAvg);

	}

}
