package ch06.practice06.bank;

import java.util.Scanner;

public class BankApplication {
	private static Account[] account = new Account[100];
	private int totalAccount;
	Scanner scan = new Scanner(System.in);

	protected void newAccount() {
//		if (account[3] != null) {
//			System.out.println("더 이상 계좌를 개설할 수 없습니다.");
//			return;
//		}

		System.out.println("------------------------------------------");
		System.out.println("                 계좌개설");
		System.out.println("------------------------------------------");
		System.out.print("계좌번호: ");
		String accNum = scan.nextLine();
		System.out.print("계좌주: ");
		String own = scan.nextLine();
		System.out.print("초기 입금액: ");
		int balance = Integer.parseInt(scan.nextLine());

		for (int i = 0; i < account.length; i++) {
			if (account[i] != null && account[i].getAccNum().equals(accNum)) {
				System.out.println("이미 사용중인 계좌번호입니다.");
				System.out.println("처음 화면으로 이동합니다.");
				break;
			} else if (i == 100) {
				System.out.println("더 이상 계좌를 개설할 수 없습니다.");
				break;
			} else if (balance < 0 || balance > 1000000) {
				account[i] = null;
				System.out.println("잔고는 0원 미만 또는 1,000,000원을 초과할 수 없습니다.");
				break;
			} else if (account[i] == null) {
				account[i] = new Account(accNum, own, balance);
				totalAccount++;
				System.out.println("계좌가 개설되었습니다.");
				break;
			}
		}

	}

	protected void accountList() {
		System.out.println("------------------------------------------");
		System.out.println("        계좌목록(개설된 총 계좌 수: " + totalAccount + ")");
		System.out.println("------------------------------------------");
		for (int i = 0; i < account.length; i++) {
			if (account[i] != null) {
				System.out.print(account[i].getAccNum() + "\t");
				System.out.print(account[i].getOwn() + "\t");
				System.out.print(account[i].getBalance() + "\n");
			} else if (account[i] == null) {
			}
		}
	}

	protected void deposit() {
		boolean found = false;
		System.out.println("------------------------------------------");
		System.out.println("                   예금");
		System.out.println("------------------------------------------");
		System.out.print("계좌번호> ");
		String accNum = scan.nextLine();
		System.out.print("예금액> ");
		int balance = Integer.parseInt(scan.nextLine());
		for (int i = 0; i < account.length; i++) {
			if (account[i] != null && account[i].getAccNum().equals(accNum)) {
				account[i].setBalance(account[i].getBalance() + balance);
				System.out.println("잔액: " + account[i].getBalance());
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("존재하지 않는 계좌번호입니다.");
		}

	}

	protected void withdraw() {
		boolean found = false;
		System.out.println("------------------------------------------");
		System.out.println("                   출금");
		System.out.println("------------------------------------------");
		System.out.print("계좌번호> ");
		String accNum = scan.nextLine();
		System.out.print("출금액> ");
		int balance = Integer.parseInt(scan.nextLine());
		for (int i = 0; i < account.length; i++) {
			if (account[i] != null && account[i].getAccNum().equals(accNum)) {
				account[i].setBalance(account[i].getBalance() - balance);
				System.out.println("잔액: " + account[i].getBalance());
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("존재하지 않는 계좌번호입니다.");
		}
	}
}
