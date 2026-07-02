package com.kh;

public class A_For {
	
	/*
	 * 반복문 : 특정 코드를 반복적으로 수행하는 문법
	 * 
	 * for문
	 * 
	 * for(초기식; 조건식;증감식;){
	        반복적으로 실행할 내용
	 * }
	 * 
	 * for문 실행순서
	 * 초기식 -> 조건식 -> 실행내용 ->증감식 (조건식이 false 나올때 까지)
	 * 
	 * 참고 : 초기식, 조건식, 증감식은 생략 가능 (;은 반드시 작성)
	 */

	public static void main(String[] args) {
		
		//method1();
		
		//method2();
		
		//method3();
		
		//method4();
		
		//method5();
		
		method6();
		
		
		
		
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
		
		
		
	
	public static void method2() {
		
			for(int i=1; i<=5; i++) {
			System.out.println(i);
		}
			
		
			
			
			
			
			
			
			
			
			
			
			
			
			//1부터10까지 출력
		for(int i =1; i<=10; i++) {
			System.out.print(i+" ");
		}
		
		//10부터 1까지
		System.out.println("");
		
		for(int i =10; i>=1;i--) {
			System.out.print(i + " ");
		}
		
		
	}
	
	
	public static void method3() {
		
		//1부터 10까지의 합
		int count=0;
		
		for(int i =1; i<=10;i++) {
			count +=i;
		}
		
		System.out.println(count);
		
	}
	
	public static void method4() {
		
		//1부터 랜덤값 ~까지의 총 합
		
		/*
		 * 랜덤값 구하는 방법
		 * Math : java.lang.Math
		 *  Math.random() 을 사용
		 *  0.0~0.9999999
		 *  
		 *  ex)1부터 10까지 랜덤 (int)(Math.random() * 10 +1)
		 */
		int random = (int)(Math.random() * 10 +1);
		int count = 0;
		
		
		System.out.println("랜덤값 : " +random);
		
		
		for(int i =1; i<=random;i++) {
			count+=i;
		
		}
		
		System.out.println(count);
		
	}
	
	public static void method5() {
		
		//6단 출력
		for (int i=1; i<=9;i++) {
			
			System.out.printf("6 x %d = %d \n", i,i*6);
			
		}
		
	}
	
	public static void method6() {
		
		for (int i1 =1; i1<=9; i1++) {
			
			for(int i2 =1; i2<=9; i2++) {
				System.out.printf("%d x %d = %d \n",i1,i2,i1*i2);
			}
			
		}
		
	}
	
	
	

}
