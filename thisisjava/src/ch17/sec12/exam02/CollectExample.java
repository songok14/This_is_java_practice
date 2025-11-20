package ch17.sec12.exam02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectExample {

	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("홍길동", "남", 92));
		list.add(new Student("유관순", "여", 87));
		list.add(new Student("선덕여왕", "여", 93));
		list.add(new Student("강감찬", "남", 95));

		Map<String, List<Student>> map = list.stream().collect(Collectors.groupingBy(s -> s.getSex()));
		map.forEach((key, value) -> {
			System.out.println(
					key + "=[" + value.stream().map(Student::toString).collect(Collectors.joining(" / ")) + "]");
		});
		System.out.println();

		Map<String, Double> avgMap = list.stream()
				.collect(Collectors.groupingBy(s -> s.getSex(), Collectors.averagingDouble(s -> s.getScore())));
		System.out.println(avgMap);

		Map<String, Long> sexMap = list.stream().collect(Collectors.groupingBy(s -> s.getSex(), Collectors.counting()));
		System.out.println("남녀 학생 수 " + sexMap);

		Map<String, Integer> maxMap = list.stream().collect(Collectors.groupingBy(s -> s.getSex(), Collectors.mapping(
				s -> s.getScore(),
				Collectors.collectingAndThen(Collectors.maxBy(Comparator.naturalOrder()), opt -> opt.orElse(null)))));
		System.out.println(maxMap);

//		Collectors.mapping(
//        s -> s.getAge(), // 나이 값을 추출
//        Collectors.maxBy(Comparator.naturalOrder())

//		System.out.println("<남성 리스트>");
//		List<Student> maleList = map.get("남");
//		maleList.stream().forEach(s -> System.out.println(s.getName()));
//		System.out.println();
//
//		System.out.println("<여성 리스트>");
//		List<Student> femaleList = map.get("여");
//		femaleList.stream().forEach(s -> System.out.println(s.getName()));

	}

}
