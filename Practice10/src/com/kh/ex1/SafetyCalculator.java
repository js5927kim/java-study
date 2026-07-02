package com.kh.ex1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SafetyCalculator {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		try {
			
			System.out.println("==안전한 나눗셈 계산기==");
			System.out.printf("첫 번째 정수를 입력하세요 : ");
			int n1 = sc.nextInt();
			System.out.printf("두 번째 정수를 입력하세요 : ");
			int n2 = sc.nextInt();
		
			int result = n1/n2;
			System.out.printf("나눗셈 결과 : %d\n", result);
			
		}
		catch(ArithmeticException e) {
			System.out.println("[예외 발생] 0으로 나눌 수 없습니다. 다시 시도해 주세요.");
		}
		catch(InputMismatchException e) {
			System.out.println("[예외 발생] 숫자만 입력할 수 있습니다");
		}
		
		System.out.println("프로그램이 안전하게 종료되었습니다.");
		
	}
		
	
}
