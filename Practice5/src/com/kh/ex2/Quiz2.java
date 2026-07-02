package com.kh.ex2;

import java.util.Scanner;

public class Quiz2 {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		
		
		
		while(true) {
			System.out.print("1 이상의 숫자를 입력하세요 : ");
			int num = sc.nextInt();
			
			
			if(num>=1) {
				for(int i =num;i>0;i--) {
					System.out.print(i + " ");
					
				}
				break;
				
				
			}
			else {
				continue;
			}
		}
		
		
	}

}
