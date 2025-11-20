package ch16.sec02.exam02;

public class ButtonExample {

	public static void main(String[] args) {
		Button btnOk = new Button();

		btnOk.setClickLitener(() -> {
			System.out.println("버튼을 클릭했습니다.");
		});

		btnOk.click();
		
		Button btnCancel = new Button();

		btnCancel.setClickLitener(() -> {
			System.out.println("취소했습니다.");
		});

		btnCancel.click();

	}

}
