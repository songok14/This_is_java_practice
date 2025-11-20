package ch12.sec03.exam02;

public class HashCodeExample {

	public static void main(String[] args) {
		Student std1 = new Student(1, "홍길동");
		Student std2 = new Student(1, "홍길동");
		Student std3 = new Student(2, "홍길동");
		Student std4 = new Student(1, "고길동");

		if (std1.hashCode() == std2.hashCode()) {
			if (std1.equals(std2)) {
				System.out.println("동등 객체입니다.");
			} else {
				System.out.println("데이터가 다릅니다.");
			}
		} else {
			System.out.println("해시코드가 다릅니다.");
		}
		System.out.println();

		if (std1.hashCode() == std3.hashCode()) {
			if (std1.equals(std3)) {
				System.out.println("동등 객체입니다.");
			} else {
				System.out.println("데이터가 다릅니다.");
			}
		} else {
			System.out.println("해시코드가 다릅니다.");
		}
		System.out.println();

		if (std1.hashCode() == std4.hashCode()) {
			if (std1.equals(std4)) {
				System.out.println("동등 객체입니다.");
			} else {
				System.out.println("데이터가 다릅니다.");
			}
		} else {
			System.out.println("해시코드가 다릅니다.");
		}
		System.out.println();

		System.out.println(std1.hashCode());
	}

}
