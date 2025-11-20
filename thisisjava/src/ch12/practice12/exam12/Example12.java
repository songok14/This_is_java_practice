package ch12.practice12.exam12;

public class Example12 {

	public static void main(String[] args) {
		Integer obj1 = 100;
		Integer obj2 = 100;
		Integer obj3 = 300;
		Integer obj4 = 300;
		
		System.out.println(obj1 == obj2);
		System.out.println(obj3 == obj4);	//-128 ~ 127 일 경우 값 비교
		
		System.out.println(obj1.equals(obj2));
		System.out.println(obj3.equals(obj4));	//128 이상일 경우 equals() 사용
		
		System.out.println(Math.ceil(5.3));
		System.out.println(Math.floor(5.3));
		System.out.println(Math.max(5.3, 2.5));
		System.out.println(Math.round(5.7));
	}

}
