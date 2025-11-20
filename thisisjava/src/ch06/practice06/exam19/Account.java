package ch06.practice06.exam19;

public class Account {
	static final int MIN_BALNANCE = 0;
	static final int MAX_BALNANCE = 1000000;

	private String name;
	private String accNum;
	private int balance;

	public Account(String name, String accNum, int balance) {
		this.name = name;
		this.accNum = accNum;
		this.balance = balance;
	}

	void setBalace(int balance) {
		if (balance >= MIN_BALNANCE && balance <= MAX_BALNANCE) {
			this.balance = balance;
		} else {
			return;
		}
	}

	
	String getName() {
		return this.name;
	}

	String getAccNum() {
		return this.accNum;
	}

	int getBalance() {
		return this.balance;
	}

}
