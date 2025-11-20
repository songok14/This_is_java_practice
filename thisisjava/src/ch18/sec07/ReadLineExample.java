package ch18.sec07;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

public class ReadLineExample {

	public static void main(String[] args) {
		try {
			InputStream is = new FileInputStream("src/ch18/sec07/ReadLineExample.java");
			Reader reader = new InputStreamReader(is, "UTF-8");
			BufferedReader br = new BufferedReader(reader);

			int lineNo = 1;
			while (true) {
				String str = br.readLine();
				if (str == null)
					break;
				System.out.println(lineNo + "\t" + str);
				lineNo++;
			}
			br.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
