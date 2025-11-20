package ch18.sec02;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class WriteExample {
	public static void main(String[] args) {
		try (OutputStream os = new FileOutputStream("C:/Temp/test2.db")) {
			byte[] arr = { 10, 20, 30, 40, 50 };
			os.write(arr);
			os.flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
