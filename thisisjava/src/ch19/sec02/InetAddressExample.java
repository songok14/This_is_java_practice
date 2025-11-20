package ch19.sec02;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressExample {

	public static void main(String[] args) {
		try {
			InetAddress ip = InetAddress.getLocalHost();
			System.out.println("내 컴퓨터 ip 주소: " + ip.getHostAddress() + "\n");

			InetAddress[] ipArr = InetAddress.getAllByName("www.naver.com");
			for (InetAddress remote : ipArr) {
				System.out.println("wwww.naver.com IP 주소: " + remote.getHostAddress());
			}
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}

	}

}
