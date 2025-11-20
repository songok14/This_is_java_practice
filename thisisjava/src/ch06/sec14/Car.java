package ch06.sec14;

public class Car {
	private int speed;
	private boolean stop;	// 객체 생성시 초기값 false

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		if (speed < 0) {
			this.speed = 0;
		} else {
			this.speed = speed;
		}
	}

	public boolean isStop() {
		return stop;
	}

	public void setStop(boolean stop) {
		this.stop = stop;
		if (stop == true)
			this.speed = 0;
	}

}
