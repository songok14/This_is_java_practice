package ch07.sec09;

public class InstanceofExample {

	public static void main(String[] args) {
		PersonInfo personInfo = new PersonInfo();
		Person p1 = new Person("홍길동");
		personInfo.personInfo(p1);

		System.out.println();

		Person p2 = new Student("고길동", 10);
		personInfo.personInfo(p2);
	}

}
