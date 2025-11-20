package ch04.practice04;

import java.util.Scanner;

public class Ch04_7 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		boolean flag = true;
		long sum = 0;

		while (flag) {
			System.out.println("=============================");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("=============================");
			System.out.print("선택> ");
			String menuNum = scanner.nextLine();

			switch (menuNum) {
			case "1" -> {
				System.out.print("예금액> ");
				sum += Long.parseLong(scanner.nextLine());
			}
			case "2" -> {
				System.out.print("출금액> ");
				sum -= Long.parseLong(scanner.nextLine());
			}
			case "3" -> {
				System.out.println("잔고> " + sum);
			}
			case "4" -> {
				flag = false;
			}
			default -> {
				System.out.println("다시 입력하세요.");
			}
			}
		}

		System.out.println("프로그램 종료");
	}

}
