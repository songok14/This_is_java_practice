package ch16.sec05;

public class Person {
	public void ordering(Comparable comparable) {
		String a = "A";
		String b = "B";

		int result = comparable.compare(a, b);

		if (result < 0) {
			System.out.println(a + "은(는) " + b + " 보다 앞에 옵니다.");
		} else if (result == 0) {
			System.out.println(a + "은(는) " + b + " 와(과) 같습니다.");
		} else {
			System.out.println(a + "은(는) " + b + " 보다 뒤에 옵니다.");
		}
	}
}
