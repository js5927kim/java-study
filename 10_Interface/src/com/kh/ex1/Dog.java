package com.kh.ex1;

public class Dog implements Animal, Baby {
	
	/*
	 *  void move();
	 *  void eat();
	 *  void makeSound();
	 */
	
	// 오버라이딩 조건 : 메소드명 / 매개변수 / 반환형
	public void move() {
		System.out.printf("네 발로 걸어갑니다...\n");
	}
	
	@Override
	public void makeSound() {
		System.out.printf("멍멍\n");
	}
	
	@Override
	public void eat() {
		System.out.printf("고기를 먹습니다..\n");
	}
	
}
