package ch05.sec03;

public class ReferenceVariableCompareExample {

	public static void main(String[] args) {
		int[] arr1 = new int[] {1,2,3};
		int[] arr2;
		int[] arr3;
		
		arr2 = new int[] {1,2,3};
		arr3 = arr2;
		
		System.out.println(arr1 == arr2); // 다른 객체 참조
		
		System.out.println(arr2 == arr3); // 같은 객체 참조
	}

}
