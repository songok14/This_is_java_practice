package ch12.practice12.exam16;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatExample {

	public static void main(String[] args) {
		Date now = new Date();
		SimpleDateFormat dtf = new SimpleDateFormat("yyyy년 MM월 dd일 E요일 hh시 mm분");
		String str = dtf.format(now);
		
		System.out.println(str);
		
	}

}
