package ch18.sec03.exam02;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class CopyExample {

	public static void main(String[] args) {
		String original = "C:/Temp/test.jpg";
		String target = "C:/Temp/test2.jpg";

		try (InputStream is = new FileInputStream(original); OutputStream os = new FileOutputStream(target)) {

//			byte[] data = new byte[1024];
//			while (true) {
//				int num = is.read(data);
//				if (num == -1)
//					break;
//				os.write(data, 0, num);
//			}
//			17~23 라인 25라인으로 대체 가능
			is.transferTo(os);

			os.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println("복사 완료");
	}

}
