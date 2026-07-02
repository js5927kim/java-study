package com.kh;

import java.util.Scanner;

public class D_Ternary {

	/*
	 * 삼항연산자 (항이 3개인 연산자)
	 * 
	 * 조건식 ? true일때 : false일때 
	 * 
	 */
	
	
	public static void main(String[] args) {
		
		//method1();
		method2();
		
	}
	
	
	public static void method1() {
		//입력한 값은 x인 경우 "종료합니다" 아니면 계속 진행합니다 출력
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("아무거나 입력 : ");
		String str = sc.next();
		
		char ch = str.charAt(0);
		
		System.out.println(ch=='x'||ch=='X'?"종료합니다":"계속 진행합니다");
		
		
		
	}
	
	public static void method2() {
		
		Scanner sc = new Scanner(System.in);
		
		/*
		 * 사용자에게 두개의 정수와 +또는-를 입력받아 연산 결과를 출력 단 +또는 -이외는 잘못입력 되었습니다 라고 출력
		 * 
		 * 입력 예시 : 10 20 +
		 * 출력 예시 : 10 + 20 = 30
		 */
		
		System.out.print("숫자 두 개와 연산자 입력 :  ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		String str = sc.next();
		
		int result1 = num1+num2;
		int result2 = num1-num2;
		
		char op = str.charAt(0);
		
		String result3 = ""+(op=='+' || op=='-'?(op=='+'?result1:result2):"잘못입력되었습니다");
		
		
		
		
		//System.out.printf(op=='+' || op"%d %c %d = %s",num1,op, num2, result3);
		
		
		
		
		
		
		
	}
	
	
	
}
