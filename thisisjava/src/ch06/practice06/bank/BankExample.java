package ch06.practice06.bank;

import java.util.Scanner;

public class BankExample {

	public static void main(String[] args) {
		BankApplication bank = new BankApplication();
		Scanner scan = new Scanner(System.in);
		boolean run = true;

		while (run) {
			System.out.println("------------------------------------------");
			System.out.println("1.계좌개설 | 2.계좌목록 | 3.예금 | 4.출금 | 5.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택> ");
			String menuNum = scan.nextLine();

			switch (menuNum) {
			case "1" -> bank.newAccount();
			case "2" -> bank.accountList();
			case "3" -> bank.deposit();
			case "4" -> bank.withdraw();
			case "5" -> {
				System.out.println("프로그램 종료");
				run = false;
			}
			default -> {
				System.out.println("다시 입력하세요.(1~5번)");
			}

			}
		}
	}

}
