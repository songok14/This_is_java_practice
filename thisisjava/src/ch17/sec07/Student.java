package ch17.sec07;

public class Student implements Comparable<Student> {
	private String name;
	private int score;

	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	@Override
	public int compareTo(Student o) {
		int com = this.name.compareTo(o.name);
		if (com != 0) {
			return this.name.compareTo(o.name);
		} else {
			return Integer.compare(o.score, this.score);
		}

	}

}
