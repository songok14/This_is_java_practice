package ch13.sec03;

public class GenericExample {

//	public static <T> Box<T> boxing(T t) {
//		Box<T> box = new Box<T>();
//		box.set(t);
//		return box;
//	}

	public static void main(String[] args) {
		Box<Integer> box1 = Box.boxing(100);
		int intValue = box1.get();
		System.out.println(intValue);

		Box<String> box2 = Box.boxing("홍길동");
		String str = box2.get();
		System.out.println(str);

	}

}
