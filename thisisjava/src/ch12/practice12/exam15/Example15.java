package ch12.practice12.exam15;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Example15 {
	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		LocalDateTime target = LocalDateTime.of(now.getYear(), 12, 31, 0, 0, 0);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일");

		long remainDay = now.until(target, ChronoUnit.DAYS);
		System.out.println(target.format(dtf) + " 까지 남은 일수: " + remainDay);
	}
}
