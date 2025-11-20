package ch07.sec09;

public class PersonInfo {
	public void personInfo(Person person) {
		System.out.println("name: " + person.name);
		person.walk();

		if (person instanceof Student student) {
			System.out.println("studentNo: " + student.studentNo);
			student.study();
		}
	}
}
