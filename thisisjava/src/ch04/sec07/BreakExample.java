package ch04.sec07;

public class BreakExample {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			System.out.print(i + "\t");
		}
		System.out.println();

		while (true) {
			int num = (int) (Math.random() * 6) + 1;
			System.out.print(num + "\t");
			sum++;
			if (num == 6) {
				System.out.println();
				break;
			}

			if (sum % 10 == 0) {
				System.out.println();
			}

		}

		System.out.println("프로그램 종료");

	}

}
