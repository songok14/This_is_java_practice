package ch17.sec01;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class StreamExample {

	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		for (int i = 0; i <= 100; i++) {
			set.add("컬렉션" + i);
		}

//		Stream<String> stream = set.stream();
//		stream.forEach(name -> System.out.println(name));

		Stream<String> paralle = set.parallelStream();
		paralle.forEach(name -> System.out.println(name + ": " + Thread.currentThread().getName()));
	}

}
