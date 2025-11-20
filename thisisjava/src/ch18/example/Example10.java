package ch18.example;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Example10 {

	public static void main(String[] args) {
		File file1 = new File("C:/Temp/dir1/photo1.jpg");
		File file2 = new File("C:/Temp/dir2");
		
		if (!file1.exists()) {
			System.out.println("원본 파일이 존재하지 않습니다.");
		} else {
			try {
				if(!file2.exists()) {
					file2.mkdirs();
				}

				FileInputStream fis = new FileInputStream("C:/Temp/dir1/photo1.jpg");
				BufferedInputStream bis = new BufferedInputStream(fis);
				FileOutputStream fos = new FileOutputStream("C:/Temp/dir2/photo2.jpg");
				BufferedOutputStream bos = new BufferedOutputStream(fos);
				
				byte[] data = new byte[1024];
				while(true) {
					int num = bis.read(data);
					if(num == -1) {
						break;
					}
					bos.write(data, 0, num);
				}
//				bis.transferTo(bos);
				bos.flush();
				
				bis.close();
				bos.close();
				System.out.println("복사가 성공되었습니다.");

			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

}
