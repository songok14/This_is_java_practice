package ch12.sec03.exam04;

public class RecordExample {

	public static void main(String[] args) {
		Person p1 = new Person("Winter", "한송이", 25);
		Person p2 = new Person("Winter", "한송이", 25);

		System.out.println(p1.id());
		System.out.println(p1.name());
		System.out.println(p1.age());
		System.out.println(p1.toString());

		System.out.println("p1.hashCode(): "+p1.hashCode());
		System.out.println("p2.hashCode(): "+p2.hashCode());
		System.out.println("p1.equals(p2): "+p1.equals(p2));

	}

}
