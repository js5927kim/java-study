package com.kh.ex3;

import java.util.Scanner;

public class Quiz3 {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("나이 입력 : ");
		int age = sc.nextInt();
		System.out.print("키 입력 : ");
		double tall = sc.nextDouble();
		
		String str = age<12 || tall<130?"보호자 동반 필수":"단독 탑승 가능";
		System.out.println(str);
		
		sc.close();
		
	}
 
}
