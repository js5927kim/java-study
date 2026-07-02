package com.kh;

import java.util.Scanner;

public class C_Logical {

	/*
	 * 논리 연산자 (이항 연산자)
	 * 두 개의 논리값을 연산 (true/false)
	 * 결과 값은 논리값
	 * 
	 * 종류 &&, ||
	 * 
	 * A && B : A,B 모두 true일 때만 true
	 * A || B : A,B 중 하나만 true여도 true
	 */
	
	
	public static void main(String[] args) {
		
		
		//method1();
		method2();
		
		
	}
	
	public static void method1() {
		
		//입력받은 값이 1~10 사이의 값인지 확인
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정수를 입력하세요 : ");
		int num = sc.nextInt();
		
		System.out.println("입력된 값은 1~10 사이에 값인가? : " + (num>=1 && num<=10));
		System.out.println("입력된 값은 1~10 범위를 벗어나는가? : " +(num<1 || num>10 ));
		
		
		
		
	}
	
	public static void method2() {
		
		//입력받은 문자가 소문자 인지 확인
		// a : 97, z : 122
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("문자 입력하세요 : ");
		String a = sc.next();
		
		char ch = a.charAt(0);
		
		boolean result = (ch>=97 && ch<=122);
		
		System.out.println("입력받은 정수는 " + (result==true?"소문자 입니다":"대문자입니다"));
		
		
		
		
		
	}
	

}
