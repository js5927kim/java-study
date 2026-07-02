package com.kh;

public class B_While {
	
	
	/*
	 * while문
	 * 
	 * 		초기식;
	 * while(조건식){
	 * 		반복적으로 실행할 내용
	 * 
	 * 		증강식;
	 * }
	 * 
	 * => 조건식 검사를 먼저 수행한 후 반복할 내용을 실행
	 * 만약 처음부터 조건식의 결과가 false 면 실행 x
	 * 
	 * 
	 * do ~ while 문
	 * 
	 * 		초기식;
	 * do {
	 * 
	 * 		반복적으로 실행할 내용
	 * 		증강식
	 * } while(조건식);

	 * => 무조건 한번 실행하고 조건에 따라 반복적으로 실행
	 * 처음 조건식의 결과가 false 면 최초 1회 실행 후 종료
	 * 
	 * 
	 */

	public static void main(String[] args) {
		
		
		// 조건을 만족하는 경우 ( true)
		//3 2 1출력
		
		int n =3;
		while(n>=1) {
			System.out.print(n + " ");
			n--;
		}
		
		System.out.println("\n------");
		
		int m =3;
		do {
			System.out.print(m + " ");
			m--;
		} 
		while(m>=1);
		
		System.out.println("\n------");
		
		int n1 = 10;
		while(n1<5) {
			System.out.println("While 동작");
		}
		
		System.out.println("\n---while 끝---");
		
		int n2 = 10;
		do {
			System.out.println("do While문 동작");
		}
		while(n2<5);
		
		System.out.println("---do while 끝---");
		
		
		
		
		
	}

}
