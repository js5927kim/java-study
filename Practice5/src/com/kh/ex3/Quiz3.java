package com.kh.ex3;

import java.util.Scanner;

public class Quiz3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.print("첫번째 숫자 입력 : ");
			int num1 = sc.nextInt();
			System.out.print("두번째 숫자 입력 : ");
			int num2 = sc.nextInt();

			if (num1 > 0 && num2 > 0 && num1!=num2) {
				if (num1 > num2) {
					for (int i = num2; i <= num1; i++) {
						System.out.print(i + " ");
					}
					break;
				} 
				else if (num1 < num2) {
					for (int i = num1; i <= num2; i++) {
						System.out.print(i + " ");
					}
					break;
				}
				

			}
			else if(num1==num2) {
				System.out.println("서로 다른숫자를 입력해주세요");
			}
			else {
				System.out.println("1 이상의 숫자를 입력해주세요");
			}

		}

	}

}
