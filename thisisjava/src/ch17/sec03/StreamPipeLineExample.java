package ch17.sec03;

import java.util.Arrays;
import java.util.List;

public class StreamPipeLineExample {

	public static void main(String[] args) {
		List<Student> list = Arrays.asList(new Student("홍길동", 10), new Student("이순신", 20), new Student("강감찬", 30));

//		Stream<Student> studentStream = list.stream();
//		IntStream scoreStream = studentStream.mapToInt(student -> student.getScore());

		double avg = list.stream().mapToInt(student -> student.getScore()).average().getAsDouble();

		System.out.println("평균 점수: " + avg);
		
		list.stream().map(s -> s.getName()).forEach(n -> System.out.println(n));
	}

}
