package ch03;

public class PracticeCh03 {

	public static void main(String[] args) {
		int top = 5;
		int bottom = 10;
		int height = 7;
		double result1 = (top + bottom) * height / 2.0;
		double result2 = (top + bottom) * height * 1.0 / 2;
		double result3 = (double) (top + bottom) * height / 2;
		double result4 = (double) ((top + bottom) * height / 2); // 괄호 안에서 계산 결과 52로 나온 후 더블로 변환하기 때문에 정확한 계산이 안됨.

		System.out.println(result1);
		System.out.println(result2);
		System.out.println(result3);
		System.out.println(result4);

	}

}
