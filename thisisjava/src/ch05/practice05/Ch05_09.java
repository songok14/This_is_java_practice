package ch05.practice05;

import java.util.Scanner;

public class Ch05_09 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int totalStudents = 0;
		int[] scores = null; // 초기화를 안하면 case 3에서 오류발생 하는이유
		boolean flag = true;

		while (flag) {
			System.out.println("=============================================");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("=============================================");
			System.out.print("선택> ");
			String menuNum = scan.nextLine();

			switch (menuNum) {
			case "1" -> {
				System.out.print("학생수> ");
				totalStudents = Integer.parseInt(scan.nextLine());
			}
			case "2" -> {
				scores = new int[totalStudents];
				if (totalStudents == 0) {
					System.out.println("학생 수를 먼저 입력하세요.");
					break;
				} else {
					for (int i = 0; i < scores.length; i++) {
						System.out.print("score[" + i + "]> ");
						scores[i] = Integer.parseInt(scan.nextLine());
					}
				}
			}
			case "3" -> {
				if (totalStudents == 0) {
					System.out.println("학생 수를 먼저 입력하세요.");
					break;
				} else if (scores == null) {
					System.out.println("점수를 먼저 입력하세요.");
				} else {
					for (int i = 0; i < scores.length; i++) {
						System.out.println("scores[" + i + "]: " + scores[i]);
					}
				}

			}
			case "4" -> {
				if (totalStudents == 0) {
					System.out.println("학생 수를 먼저 입력하세요.");
					break;
				} else if (scores == null) {
					System.out.println("점수를 먼저 입력하세요.");
				} else {
					System.out.print("분석> ");
					int max = 0, sum = 0;
					double avg = 0;
					for (int i = 0; i < scores.length; i++) {
						sum += scores[i];
						max = (max < scores[i]) ? scores[i] : max;
//					if (max < scores[i]) {
//						max = scores[i];
//					}
					}
					avg = (double) sum / totalStudents;
					System.out.println("최고 점수: " + max);
					System.out.println("평균 점수: " + avg);
				}
			}
			case "5" -> {
				flag = false;
			}
			default -> {
				System.out.println("다시 입력하세요.");
			}
			}
		}

		System.out.println("프로그램 종료");

	}

}
