package com.kh.method;

public class method2 {
	/*
	 * 메소드 오버로딩
	 * :하나의 클래스 안에서 같은 이름의 메소드를 쓰는것
	 * -매개변수의 개수, 순서, 자료형이 달라야된다 
	 */
	
	public static void main(String[] args) {
		
		double db = add(15.5,8.8);
		int num = add(2,11);
		System.out.println(db);
		
	}
	
	/**
	 * add 메소드
	 *  : 두 정수의 합을 반환하는 메소드
	 *  
	 *  전달받아야 하는 값 => 2개 전달 받아야함 
	 *  결과값 => 1개
	 */
	public static int add(int i1, int i2) {
		return i1 + i2;
	}
	
	
	//public static double add(int i1, int i2){}
	//-> 오버로딩이 적용되지 않는이유
	// : 매개변수의 자료형과 순서, 개수가 같아서
	
	
	/**
	 * add 메소드
	 * 두 실수의 합을 반환하는 메소드
	 * @param n1 첫번째 실수형 데이터
	 * @param n2 두번째 실수형 데이터
	 * @return
	 */
	public static double add(double n1, double n2) {
		return n1+n2;
	}
	

}
