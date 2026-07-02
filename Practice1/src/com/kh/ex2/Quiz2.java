package com.kh.ex2;

import java.util.Scanner;

public class Quiz2 {
	
	
	public static void main(String[] args) {
	/*
	 * 이름을 입력하세요: 이순신
		나이를 입력하세요: 25
	 */
	Scanner sc = new Scanner(System.in);
	
	String name;
	int age;
	
	System.out.print("이름을 입력하세요 : ");
	name = sc.nextLine();
	System.out.print("나이를 입력하세요 : ");
	age = sc.nextInt();
	
	System.out.printf("%s님(%d세)의 자바학습을 환영합니다.  \n", name, age);
	
	
	
	
	sc.close();
	
	
	}
	
}
