package ch13.practice.exam03;

public class ContainerExample {

	public static void main(String[] args) {
		Container<String, String> con1 = new Container<String, String>();
		Container<String, Integer> con2 = new Container<String, Integer>();

		con1.setKey("홍길동", "도적");
		String name1 = con1.getKey();
		String job = con1.getValue();
		System.out.println(name1 + "\t" + job);

		con2.setKey("홍길동", 35);
		String name2 = con2.getKey();
		int age = con2.getValue();
		System.out.println(name2 + "\t" + age);

	}

}
