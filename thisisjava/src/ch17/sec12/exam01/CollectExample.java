package ch17.sec12.exam01;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectExample {

	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("홍길동", "남", 92));
		list.add(new Student("이순신", "남", 87));
		list.add(new Student("선덕여왕", "여", 93));
		list.add(new Student("강감찬", "남", 95));

		List<Student> maleList = list.stream().filter(s -> s.getSex().equals("남")).toList();
		System.out.println("<남성 리스트>");
		maleList.forEach(s -> System.out.println(s.getName()));
		System.out.println();

		List<Student> femaleList = list.stream().filter(s -> s.getSex().equals("여")).collect(Collectors.toList());
		System.out.println("<여성 리스트>");
		femaleList.forEach(s -> System.out.println(s.getName()));
		System.out.println();

		List<Student> scoreList = list.stream().filter(s -> s.getScore() >= 90).collect(Collectors.toList());
		System.out.println("<90점 이상 리스트>");
		scoreList.forEach(s -> System.out.println(s.getName()));
		System.out.println();

		Map<String, Integer> map = list.stream().filter(s -> s.getSex().equals("남"))
				.collect(Collectors.toMap(s -> s.getName(), s -> s.getScore()));
		System.out.println(map);

	}

}
