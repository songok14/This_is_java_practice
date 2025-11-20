package ch17.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
		List<Member> list = Arrays.asList(new Member("홍길동","개발자"),new Member("김나리","디자이너"),new Member("신용권","개발자"));
		
		Map<String, List<Member>> map = list.stream().collect(Collectors.groupingBy(m->m.getJob()));
		
		List<Member> list1 = map.get("개발자");
		list1.stream().forEach(m->System.out.println(m));
		System.out.println();
		
		map.get("디자이너").stream().forEach(m->System.out.println(m));
	}

}
