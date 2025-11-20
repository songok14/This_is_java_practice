package ch14.sec06.exam02;

public class WaitNotifyExample {

	public static void main(String[] args) {
		WorkObject workObject = new WorkObject();
		
		ThreadA A = new ThreadA(workObject);
		ThreadB B = new ThreadB(workObject);
		
		A.start();
		B.start();
		
	}

}
