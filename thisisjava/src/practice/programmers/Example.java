package practice.programmers;

public class Example {
	public static void main(String[] args) {
		Solution sol = new Solution();

		int[][] data = { { 1, 20300104, 100, 80 }, { 2, 20300804, 847, 37 }, { 3, 20300401, 10, 8 } };
		String ext = "date";
		int val_ext = 20300501;
		String sort_by = "remain";

		System.out.println(sol.solution(data, ext, val_ext, sort_by));
	}

}
