package com.kh.ex2;

import java.util.Scanner;

public class Quiz2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("지불할 돈  : ");
		int mn = sc.nextInt();
		
		System.out.print("물건 가격 : ");
		int price = sc.nextInt();
		
		int i1 = mn-price;
		
		int i1000 = i1/1000;
		int i100 = i1%1000/100;
		
		
		
		System.out.printf("지불한 가격 : %d원 \n",mn);
		System.out.printf("물건 가격 : %d원 \n",price);
		System.out.printf("거스름돈 : %d원 \n", i1);
		System.out.printf("천원 : %d장, 100원 : %d개",i1000,i100);
		
	}

}
