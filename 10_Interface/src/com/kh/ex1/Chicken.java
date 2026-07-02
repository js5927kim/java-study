package com.kh.ex1;

public class Chicken implements Animal{

	
	@Override
	public void move() {
		System.out.printf("두 발로 걸어갑니다..\n");
	}

	@Override
	public void eat() {
		System.out.printf("지렁이를 먹습니다...\n");
	}

	@Override
	public void makeSound() {
		System.out.printf("꼬끼오\n");
	}
	
	
	
	
}
