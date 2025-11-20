package ch04.practice04;

public class Ch04_6 {
	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				System.out.print("*");
				if(j==i) {
					System.out.println();
					break;
				}
			}
		}
	}
}
