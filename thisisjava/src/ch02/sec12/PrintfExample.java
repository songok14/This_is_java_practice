package ch02.sec12;

public class PrintfExample {

	public static void main(String[] args) {
		int value = 123;
		System.out.printf("가격: %d원\n", value);
		System.out.printf("가격: %6d원\n", value);
		System.out.printf("가격: %-6d원\n", value);
		System.out.printf("가격: %06d원\n", value);

		double area = 10 * 10 * 3.141592;
		System.out.printf("원의 넓이: %010.3f\n", area);

		String name = "홍길동";
		String job = "의적";
		System.out.printf("%6d | %-10s | %10s\n", 1, name, job);

		// 문자열 패딩 방법
		String padded = String.format("%10s", "Java").replace(' ', '_');
		System.out.println(padded); // "000000Java"
	}

}
