package ch06.practice06.exam19;

import java.util.Scanner;

public class BankApplication {
	private static Account[] account = new Account[100];
	private static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		boolean run = true;

		while (run) {
			System.out.println("------------------------------------------");
			System.out.println("1.계좌생성 | 2.계좌목록 | 3.예금 | 4.출금 | 5.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택> ");
			String menuNum = scan.nextLine();
			switch (menuNum) {
			case "1" -> newAccount();
			case "2" -> accountList();
			case "3" -> deposit();
			case "4" -> withdraw();
			case "5" -> {
				System.out.println("프로그램 종료");
				run = false;
			}
			default -> {
				System.out.println("다시 입력하세요.(1~5 중 선택)");
			}
			}
		}
	}

	private static void newAccount() {
//		if (account[3] != null) {
//			System.out.println("계좌를 더이상 개설할 수 없습니다.");
//			return;
//		}

		System.out.print("계화번호: ");
		String accNum = scan.nextLine();
		System.out.print("계좌주: ");
		String name = scan.nextLine();
		System.out.print("초기입금액: ");
		int balance = Integer.parseInt(scan.nextLine());

		for (int i = 0; i < account.length; i++) {
			if (account[i] == null) {
				account[i] = new Account(name, accNum, balance);
				System.out.println("결과: 계좌가 생성되었습니다.");
				break;
			}

		}

	}

	private static void accountList() {
		System.out.println("------");
		System.out.println("계좌목록");
		System.out.println("------");
		for (int i = 0; i < account.length; i++) {
			if (account[i] == null) {
				break;
			} else {
				System.out.print(
						account[i].getAccNum() + "\t" + account[i].getName() + "\t" + account[i].getBalance() + "\n");
			}
		}

	}

	private static void deposit() {
		System.out.println("---");
		System.out.println("예금");
		System.out.println("---");
		System.out.print("계좌번호: ");
		String accNum = scan.nextLine();
		System.out.print("예금액: ");
		int balance = Integer.parseInt(scan.nextLine());
		for (int i = 0; i < account.length; i++) {
			if (account[i].getAccNum().equals(accNum)) {
				account[i].setBalace(account[i].getBalance() + balance);
				break;
			} else if(account[i].getAccNum().equals(null) || !account[i].getAccNum().equals(accNum)) {
				System.out.println("없는 계좌입니다.");
				break;
			}
		}

	}

	private static void withdraw() {
		System.out.println("---");
		System.out.println("출금");
		System.out.println("---");
		System.out.print("계좌번호: ");
		String accNum = scan.nextLine();
		System.out.print("출금액: ");
		int balance = Integer.parseInt(scan.nextLine());
		for (int i = 0; i < account.length; i++) {
			if (account[i].getAccNum().equals(accNum)) {
				if (account[i].getBalance() < balance) {
					System.out.println("잔고가 부족합니다.");
					break;
				}
				account[i].setBalace(account[i].getBalance() - balance);
				break;
			} else {
				System.out.println("없는 계좌입니다.");
				break;
			}
		}
	}

}
