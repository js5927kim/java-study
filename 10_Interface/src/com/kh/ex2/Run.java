package com.kh.ex2;

import java.util.Scanner;

public class Run {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("====넓이 구하기===\n");
		System.out.printf("1. 원 넓이 \n");
		System.out.printf("2. 사각형 넓이\n");
		System.out.print(": ");
		int num = sc.nextInt();
		
		if(num==1) {
			System.out.printf("반지름 입력 : ");
			double r1 = sc.nextDouble();
			Circle c1 = new Circle(r1);
			double result = c1.calculateArea();
			System.out.println(result);
		}
		if(num==2) {
			System.out.print("가로 길이 입력 : ");
			double d1 = sc.nextDouble();
			System.out.print("세로 길이 입력 : ");
			double d2 = sc.nextDouble();
			Rectangle r1 = new Rectangle(d1, d2);
			double result = r1.calculateArea();
			System.out.print(result);
		}
		
		//		Shape[] arr = new Shape[2];
//		arr[0] = new Circle(2);
//		arr[1] = new Rectangle(2, 3);
//				
//		
//		
//		for (Shape s : arr) {
//			if(s instanceof Circle) {
//				System.out.print("원의 넓이 : ");
//			}
//			else if(s instanceof Rectangle) {
//			System.out.print("사각형의 넚이 : ");
//			}
//			System.out.println(s.calculateArea());
//		}

		
	}

}
