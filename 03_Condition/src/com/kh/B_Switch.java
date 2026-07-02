package com.kh;

import java.util.Scanner;

public class B_Switch {
	
	/*
	 * 조건문 switch
	 * 동등 비교를 통해 흐름을 제어
	 * 
	 *  switch(비교대상){
	 *  	case 값1:
	 *  		비교대상과 값1이 같을때 실행할 내용
	 *  		break;
	 *  	case 값2:
	 *  		비교대상과 값2가 같을때 실행할 내용
	 *  		break;
	 *  	default:
	 *  		모든 case에 해당 하지 않을 때 실행할 내용
	 *  		break;
	 *  }
	 */
	
	public static void main(String[] args) {
		
		
	//	method1();
		method2();
		
	}
	
	public static void method1() {
		
		Scanner sc = new Scanner(System.in);
		
		/*
		 * 정수를 입력 받아 조건에 맞게 출력
		 * 1. 빨간색
		 * 2. 노란색
		 * 3. 초록색
		 * 그외 검은색
		 */
		
		System.out.print("정수 입력: ");
		int num = sc.nextInt();
		
		switch(num) {
		
			case 1:
				System.out.println("빨간색");
				break;
			case 2:
				System.out.println("노란색");
				break;
			case 3:
				System.out.println("초록색");
				break;
			default:
				System.out.println("검은색");
				break;
		
		}
	
		
	}
	
	public static void method2() {
		
		/*
		 * 02_Operator 프로젝트 D_Ternary 클래스 method2 내용 스위치 사용
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("숫자 두개와 연산자 입력 : ");
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		String str = sc.next();
		char ch = str.charAt(0);
		
		switch(ch) {
			
			case ('+'):
				System.out.printf("%d + %d = %d", num1,num2,(num1+num2));		
				break;
			case ('-'):
				System.out.printf("%d - %d = %d", num1,num2,(num1-num2));
				break;
			case ('*'):
				System.out.printf("%d * %d = %d", num1,num2,(num1*num2));
				break;
			case ('/'):
				System.out.printf("%d / %d = %d", num1,num2,(num1/num2));
				break;
			case ('%'):
				System.out.printf("%d % %d = %d", num1,num2,(num1%num2));
				break;
			default:
				System.out.println("잘못입력되었습니다");
				break;
		}
		
		
	}
	
	
	

}
