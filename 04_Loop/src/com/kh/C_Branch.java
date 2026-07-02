package com.kh;

public class C_Branch {
	
	/*
	 * 분기문
	 * -break : 제어문 내에서 사용 시 강제로 종료
	 * 
	 * -continue : 반복문 내에서 사용 시 뒤의 문장들을 실행하지 않고
	 * 					for 문의 경우 증감식으로
	 * 					while 문의 경우 조건식으로 이동
	 * 
	 */
	
	
	public static void main(String[] args) {
		
		//method1();
		method2();
		
	}
	
	
	public static void method1() {
		
		//1부터100사이에 랜덤값을 출력
		//단 해당 값이 짝수일 경우 반복문 종료
		
		while (true) {
			int random = (int)(Math.random()*100+1);
			
			if(random%2==0) {
				System.out.println("짝수 : " + random);
				break;
			}
			else {
				System.out.println(random);
			}
			
		}
		
		
	}
	
	public static void method2() {
		
		//1부터 100까지의 정수 중에 3의 배수이거나 5의 배수를 제외한 총 합 구하기
		// int i =1
		// i ++
		// i<=100
		int sum =0;
		for (int i =1; i<=100; i++) {
			
			if(i%3==0||i%5==0) {
				
				continue;
			}
			else {
				sum +=i;
			}
			
		}
		System.out.println(sum);
		
		
	}
	
	
	

}
