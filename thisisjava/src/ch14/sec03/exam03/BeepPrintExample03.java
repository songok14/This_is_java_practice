package ch14.sec03.exam03;

public class BeepPrintExample03 {

	public static void main(String[] args) {
		Worker thread = new Worker();
		thread.start();

		for (int i = 0; i < 5; i++) {
			System.out.println("띵");
			try {
				Thread.sleep(500);
			} catch (Exception e) {

			}
		}
	}

}
