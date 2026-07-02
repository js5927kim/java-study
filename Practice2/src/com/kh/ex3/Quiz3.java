package com.kh.ex3;

import java.util.Scanner;

public class Quiz3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		char a;
		
		System.out.print("소문자 입력: ");
		String str = sc.next();
		
		//특정 위치의 한 문자만 추출  : 문자열.charAt(위치);
		
		a = str.charAt(0);
		
		//소문자를 대문자로 
		
		System.out.println("=====" + a);
		
		
		char result = (char)(a-32);
		
		System.out.println(result);
		
		
		sc.close();
		
		
		
		
	}

}
