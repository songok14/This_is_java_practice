package ch14.sec07.exam01;

public class SafeStopExample {

	public static void main(String[] args) {
		PrintThread print = new PrintThread();
		print.start();
		
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e) {}
		
		print.setStop(true);
	}

}
