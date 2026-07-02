package com.kh.ex1;

import java.util.Scanner;

public class Quiz1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("한 변의 길이 입력 : ");
		int i1 = sc.nextInt();
		
		System.out.println("둘레의 길이 : " + 4*i1);
		System.out.println("넓이 : " + i1*i1);
		
		
	}

}
