package ch16.practice.exma08;

public class Example {
	private static Student[] students = { new Student("홍길동", 90, 96), new Student("이순신", 95, 93) };

	public static double avg(Function<Student> fun) {
		int sum = 0;
		for (Student s : students) {
			sum += fun.apply(s);
		}
		double avg = (double) sum / students.length;
		return avg;
	}

	public static void main(String[] args) {
		double englishAvg = avg(s -> s.getEnglishScore());
		System.out.println("영어 평균 점수: " + englishAvg);

		double mathAvg = avg(s -> s.getMathScore());
		System.out.println("수학 평균 점수: " + mathAvg);
	}

}
