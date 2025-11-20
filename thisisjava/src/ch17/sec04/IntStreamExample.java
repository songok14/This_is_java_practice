package ch17.sec04;

import java.util.stream.IntStream;

public class IntStreamExample {

	public static void main(String[] args) {
		int sum = IntStream.rangeClosed(1, 100).sum();
		System.out.println(sum);
	}

}
