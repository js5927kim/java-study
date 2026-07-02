package com.kh.run;

import com.kh.menu.*;


public class Run {

	public static void main(String[] args) {
		
		//Drink 타입의 크기가 2인 배열 생성
		Drink[] menu = new Drink[2];
		
		menu[0] = new Americano("아메리카노", 2000);
		menu[1] = new Latte("라떼", 3000);
		
		System.out.printf("===My Cafe==========\n");
		for(int i =0; i<menu.length; i++) {
			String name = menu[i].getName();
			int price = menu[i].getPrice();
			System.out.printf("%s 가격 : %d원 \n", name, price);
			menu[i].order();
		}
		
		
		
		
		
		
	}

}
