package ch02.sec11;

public class VariableScopeExample {

	public static void main(String[] args) {
		int v1 = 15;

		if (v1 == 15) {
			int v2 = 100;
			System.out.println("if문 내 v2: " + v2);		
		}

		int v2 = 10;
		int v3 = v1 + v2 + 5;
		System.out.println("v1: " + v1);		
		System.out.println("v2: " + v2);		
		System.out.println("v3: " + v3);		
	}

}
