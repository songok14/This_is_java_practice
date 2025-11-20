package ch06.practice06.exam16_17;

public class Printer {
	
	public static void println(int... values) {
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i]);
		}
		System.out.println();
	}

	public static void println(boolean... values) {
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i]);
		}
		System.out.println();
	}

	public static void println(double... values) {
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i]);
		}
		System.out.println();
	}

	public static void println(String... values) {
		for (int i = 0; i < values.length; i++) {
			System.out.print(values[i]);
		}
		System.out.println();
	}
	
}
