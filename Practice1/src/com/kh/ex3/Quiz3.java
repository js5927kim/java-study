package com.kh.ex3;

import java.util.Scanner;

/*
 * 상품명을 입력하세요: 아메리카노
	수량을 입력하세요: 3
	단가를 입력하세요: 4100.5
	
	
	--- 장바구니 영수증 ---
	상품명    : 아메리카노
	수량      : 3 잔
	단가      : 4100.50 원
	----------------------
총 금액   : 12301.50 원
	
 * */




public class Quiz3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String menu;
		int count;
		double uprice;
		
		
		System.out.print("상품명을 입력하세요 : ");
		menu  = sc.nextLine();
		System.out.print("수량을 입력하세요 : ");
		count = sc.nextInt();
		System.out.print("단가를 입력하세요 : ");
		uprice = sc.nextDouble();		
		
		
		System.out.println("---장바구니 영수증---");
		System.out.printf("메뉴 : %s \n", menu);
		System.out.printf("수량 : %d \n", count);
		System.out.printf("단가 : %.2f \n", uprice);
		System.out.println("-------------");		
		System.out.printf("총 금액 : %.2f \n", count * uprice);
		
		
		
		sc.close();
		
		
	}
	
}
