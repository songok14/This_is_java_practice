package ch17.sec06;

import java.util.Arrays;
import java.util.List;

public class FlatMappingExample {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("10,20,30", "40,50");
		list.stream()
			.flatMapToInt(d -> {
			String[] strArr = d.split(",");
			int[] intArr = new int[strArr.length];
			for (int i = 0; i < strArr.length; i++) {
				intArr[i] = Integer.parseInt(strArr[i].trim());
			}
			return Arrays.stream(intArr);
		}).forEach(number -> System.out.println(number));

	}

}
