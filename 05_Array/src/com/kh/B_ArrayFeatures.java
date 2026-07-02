package com.kh;

public class B_ArrayFeatures {
	
	/*
	 * 변수 종류 
	 * -일반변수(기본 자료형)
	 *  : 실제 데이터(리터럴)를 메모리에 바로 저장하는 변수
	 *  : stack 영역에 저장!
	 *  : 기본 자료형 => char, boolean, byte, short, int, long, float, double
	 *  
	 * -참조변수(참조 자료형)
	 *  : 실제 데이터(리터럴)는 heap 영역에 저장하고, 그 곳의 주소값을 저장하는 변수
	 *  
	 *  
	 * 배열 특징
	 * -생성한 후 직접 값을 초기화하지 않아도 기본값으로 초기화가 된다
	 *  heap이라는 영역은 빈 공간으로 존재할 수 없어서 공간이 만들어질 때 JV에 의해서 기본값으로 초기화된다
	 *  
	 * -단점 : 한번 생성한 후 배열의 크기를 변경할 수 없다
	 *     ->크기를 변경하고 싶을 경우 새로 생성해야 된다
	 *  
	 */
	
	
	public static void main(String[] args) {
		
		// 정수형 배열 iArr 선언하고 크기가 10인 배열 생성
		int[] iArr = new int[10];
		
		// 실수형 배열 dArr 선언하고 크기가 4인 배열 생성
		double[] dArr = new double[4];
		
		//iArr 값 출력
		for(int i =0;i<iArr.length;i++) {
			System.out.println(iArr[i]);
		}
		System.out.println("=========================");
		
		for(int i=0;i<dArr.length;i++) {
			System.out.println(dArr[i]);
		}
		System.out.println("------------------------------");
		
		System.out.println(iArr);
		System.out.println(dArr);
		
		int[] arr = null;
		
		
	}
}
