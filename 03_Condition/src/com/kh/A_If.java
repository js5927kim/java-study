package com.kh;

import java.util.Scanner;

public class A_If {

	/*
	 * 기본적으로 프로그램은 순차적으로 실행한다
	 * 순차적인 흐름을 바꿀 때 제어문을 사용하여 처리 가능
	 * 
	 * 조건문 if
	 * 
	 * 
	 * 
	 */
	
	public static void main(String[] args) {
		
		//method1();
		method2();
		
	}
	
	public static void method1() {
		
		
		Scanner sc= new Scanner(System.in);
		//입력받은 값이 1 ~ 10 사이의 값이면 해당 값을 출력 아니면 범위를 벗어났습니다.
		
		System.out.print("숫자 입력 : ");
		int num = sc.nextInt();
		
		if (num>=1 && num<=10) {
			System.out.println(num);
		}
		else {
			System.out.println("범위를 벗아났습니다.");
		}
		
		sc.close();
		
	
	}
	
	
	public static void method2() {
		
		/*
		 * 주민번호를 입력받아서 성별 출력
		 * 단 -를 포함하여 입력받은 길이가 14자가 아닌 경우 
		 * "잘못 입력되었습니다" 출력
		 * 
		 * 문자열 길이 : 문자열.length()
		 * 특정 위치의 한 문자만 추출 : 문자열 charAt()
		 */
		
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("주민번호 입력(-포함): ");
		String ssn = sc.nextLine();
		
		if(ssn.length() == 14) {
			if(ssn.charAt(7)=='1' || ssn.charAt(7)=='3') {
				System.out.println("남자입니다");
			}
			else if(ssn.charAt(7)=='2' || ssn.charAt(7)=='4') {
				System.out.println("여자입니다");
			}
			else {
				System.out.println("잘못 입력되었습니다");
			}
		}
		else {
			System.out.println("잘못 입력되었습니다");
		}
		
		
		
	}
	

}
