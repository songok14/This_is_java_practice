package ch15.practice.exam10;

import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		TreeSet<Student> tree = new TreeSet<>();
		tree.add(new Student("blue", 96));
		tree.add(new Student("hong", 86));
		tree.add(new Student("white", 92));
		
		Student student = tree.last();
		System.out.println(student.score);
		System.out.println(student.id);
	}

}
