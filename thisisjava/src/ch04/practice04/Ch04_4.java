package ch04.practice04;

public class Ch04_4 {
	public static void main(String[] args) {
		for (int i = 1; i <= 10; i++) {
			System.out.print(i + "\t");
		}
		
		System.out.println();
		
		while(true) {
			int x = (int) (Math.random() * 6) + 1;
			int y = (int) (Math.random() * 6) + 1;
			System.out.print("(" + x + " ," + y + ")\t");
			if((x+y) == 5) {
				break;
			}
		}
	}
}
