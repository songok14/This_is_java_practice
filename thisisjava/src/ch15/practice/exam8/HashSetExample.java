package ch15.practice.exam8;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

	public static void main(String[] args) {
		Set<Student> set = new HashSet<Student>();

		set.add(new Student(1, "홍길동"));
		set.add(new Student(2, "이순신"));
		set.add(new Student(1, "강감찬"));

		System.out.println("저장된 객체 수: " + set.size());
		for (Student s : set) {
			System.out.println(s.studentNum + ": " + s.name);
		}
	}

}
