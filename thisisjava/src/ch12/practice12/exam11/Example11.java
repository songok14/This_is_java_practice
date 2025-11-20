package ch12.practice12.exam11;

import java.util.StringTokenizer;

public class Example11 {
	public static void main(String[] args) {
		String str = "아이디,이름,패스워드";

		StringTokenizer data = new StringTokenizer(str, ",");
		
		while(data.hasMoreTokens()) {
			System.out.println(data.nextToken());
		}
	}
}
