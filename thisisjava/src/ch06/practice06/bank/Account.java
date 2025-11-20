package ch06.practice06.bank;

public class Account {
	protected static final int MIN_BALANCE = 0;
	protected static final int MAX_BALACE = 1000000;

	private int balance;
	private String own;
	private String accNum;

	Account(String accNum, String own, int balance) {
		this.balance = balance;
		this.accNum = accNum;
		this.own = own;
	}

	protected void setBalance(int balance) {
		if (balance >= MIN_BALANCE && balance <= MAX_BALACE) {
			this.balance = balance;
		} else {
			System.out.println("잔고는 0원 미만 또는 1,000,000원을 초과할 수 없습니다.");
			return;
		}
	}

	protected void setOwn(String own) {
		this.own = own;
	}

	protected void setAccNum(String accNum) {
		this.accNum = accNum;
	}

	protected int getBalance() {
		return this.balance;
	}

	protected String getOwn() {
		return this.own;
	}

	protected String getAccNum() {
		return accNum;
	}
}
