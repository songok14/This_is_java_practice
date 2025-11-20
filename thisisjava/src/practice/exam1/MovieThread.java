package practice.exam1;

public class MovieThread extends Thread {

	@Override
	public void run() {
		while (true) {
			System.out.println("동영상을 재생합니다.");
			try {
				Thread.sleep(1);
			} catch (InterruptedException e) {
				break;
			}
			
//			if(this.isInterrupted()) {
//				break;
//			}

		}
	}

}
