package com.kh.ex1;

import java.util.Scanner;

public class Run {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		//사용자가 선택한 메뉴에 따라 동물 객체를 저장(배열 크기3)
		
		Animal[] animals = new Animal[3];
		
		for(int i =0; i<animals.length; i++) {
			
			System.out.printf("=====동물을 선택하시오====\n");
			System.out.printf("1. 강아지 \n");
			System.out.printf("2. 닭 \n");
			System.out.print(" : ");
			
			int num = sc.nextInt();
			
			if(num==1) {
				animals[i] = new Dog();
			}
			else if(num==2) {
				animals[i] = new Chicken();
			}
			
		}
		
		for(Animal ani : animals) {
			
			ani.makeSound();
			
			if(ani instanceof Baby) {
				System.out.println("아기라서 움직일 수 없습니다...");
			}
			else {
				ani.move();
			}
		}
		
		
	}

}
