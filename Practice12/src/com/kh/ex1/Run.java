package com.kh.ex1;

import java.time.LocalDate;
import java.util.Scanner;

public class Run {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int date = LocalDate.now().getYear();
	
		
		System.out.print("주민번호 입력 : ");
		String i = sc.next();

	
		
		char s = i.charAt(7);
		String born = i.substring(0,2);
		
		System.out.println(s);
		
		int birth = Integer.valueOf(born);
		int age = date-birth+1;
		
		switch(s) {
		case '1':
			System.out.printf("19%s년생 출생 / 성별 : 남성 / 나이 : %d\n",born,age);
			break;
		case '2':
			System.out.printf("19%s년생 출생 / 성별 : 여성 / 나이 : %d\n",born,age);
			break;
		case '3':
			System.out.printf("20%s년생 출생 / 성별 : 남성 / 나이 : %d\n",born,age);
			break;
		case '4':
			System.out.printf("20%s년생 출생 / 성별 : 여성 / 나이 : %d\n",born,age);
			break;
		default:
				System.out.println("올바르지 않은 주민번호 입니다");
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
