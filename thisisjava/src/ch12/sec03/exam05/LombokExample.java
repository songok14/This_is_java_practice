package ch12.sec03.exam05;

public class LombokExample {

	public static void main(String[] args) {
		Member m1 = new Member();
		Member m2 = new Member("이여름");
		Member m3 = new Member("Summer", "이여름", 30);

		System.out.println(m3.getClass());
		System.out.println(m3.getAge());
		System.out.println(m3.getId());
		System.out.println(m3.getName());
		System.out.println("m1: " + m1.toString());
		System.out.println("m2: " + m2.toString());
		System.out.println("m3: " + m3.toString());

		System.out.println("m1 == m3 ? " + m1.equals(m3));
		m1.setAge(30);
		m1.setId("Summer");
		m1.setName("이여름");
		System.out.println("m1 == m3 ? " + m1.equals(m3));
	}

}
