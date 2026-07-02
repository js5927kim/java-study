package com.kh;

public class B_Cast {

	public static void main(String[] args) {
		
		
		//autoCasting();
		forceCasting();
		
		
	
	}
	
	
	public static void forceCasting() {
		
		
		/*
		 * 강제 형변환
		 * : 자동형변환이 되지 않는 경우 직접 형변환 
		 */
		
		//실수형 변수 d1에 4.0 이라는 값 저장
		//정수형 변수 i1에 50이라는 값 저장
		double d1 =4.0;
		int i1 = 50;
		
		int result = (int)(d1 + i1);
		
		int i2 =290;
		byte i3 = (byte)i2;
		System.out.println(i3);
		
		
	}
	
	
	public static void autoCasting() {
		
		/*
		 * 자동 형변환
		 * : 값의 범위가 작은 자료형에서 넓은 자료형으로 자동 형변환
		 */
		
		// 정수형 변수 i1에 12라는 값 저장 
		// 실수형 변수 d1에 i1의 값을 저장
		
		int i1 = 12;
		double d1 = i1;
		
		System.out.println(d1);
		
	}

}
