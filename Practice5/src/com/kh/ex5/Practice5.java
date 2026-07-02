package com.kh.ex5;

import java.util.Scanner;

public class Practice5 {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.print("정수 입력 : ");
		int num = sc.nextInt();
		
		for(int i =num;i>=1;i--) {
			
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		
	}

}
