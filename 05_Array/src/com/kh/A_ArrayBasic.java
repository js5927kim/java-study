package com.kh;

public class A_ArrayBasic {
	
	/*
	 * 변수 : 하나의 이름으로 하나의 데이터를 다루는 것
	 * 배열 : 하나의 이름으로 여러 개의 데이터를 다루는 것
	 * 
	 * 
	 * 선언 : 여러 개의 데이터를 다루기 위한 배열의 형태를 선언
	 * 		자료형[] 변수명; // 권장
	 *
	 * 생성(할당) : 배열에 몇 개의 데이터를 저장할 것인지 크기를 지정해서 공간 할당
	 * 		new 자료형[배열 크기];
	 * 
	 * 선언과 동시에 할당
	 *   자료형[] 변수명 = new 자료형[배열크기];
	 *   
	 *   값 대입 => 각 위치에 값을 저장. 인덱스를 사용하여 저장
	 *   인덱스 위치는 0부터
	 *   변수명[인덱스] = 값;
	 *   
	 *   배열 선언가 동시에 값을 한번에 저장
	 *   자료형[] 변수명 = {값1, 값2, 값3,.....};
	 *   
	 *   자료형과 값의 타입이 같은지 확인
	 * 
	 */
	
	public static void main(String[] args) {
			
		// 정수형 배열 arr 선언
		
		int[] arr; 
		// arr 변수에 크기가 5인 배열 생성
		arr = new int[5];
		System.out.println(arr[0]);
		
		
		for(int i =0;i<arr.length;i++) {
			arr[i] = i+1;
			System.out.println(arr[i]);
		}
		
		
		
		
		
		
		
		
		
		
	}
	
}
