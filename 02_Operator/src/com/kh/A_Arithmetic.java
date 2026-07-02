package com.kh;

public class A_Arithmetic {
	
	/*
	 * 산술 연산자(이항 연산자) =>  + - * / %
	 *  
	 * 우선 순위 : * / % > + - 
	 */
	
	
	public static void main(String[] args) {
		
		
		//method1();
		method2();
	}
	
	
	public static void method1() {
		
		// 10, 3 값을 n1, n2 변수에 저장
		
		int n1 = 10;
		int n2 = 3;
		
		// n1 n2의 합 차 곱 몫 나머지 출력
		
		System.out.println(n1+n2);
		System.out.println(n1-n2);
		System.out.println(n1*n2);
		System.out.println(n1/n2);
		System.out.println(n1%n2);
		
	}
	
	public static void method2() {
		
		
		int a = 5;
		int b = 10;
		
		int c = ++a +b; // , a=6
		int d = c / a; // 
		int e = c % a; // 
		int f = e++; //f=4, e = 5
		int g = --b + d--; //13 c=15 d=1
		int h = 2;
		int i = a++ +b / (--c /f) * (g-- - d) % (++e + h); 
		
		
		// a : 7, b: 9, c : 15, d: 9, e: 6, f: 4, g: 10, h: 2,
		
		System.out.println(i);
		System.out.println(a);
		System.out.println(b);
		System.out.println(d);
		System.out.println(f);
		System.out.println(e);
		System.out.println(f);
		System.out.println(g);
		System.out.println(h);
		
		
		
		
		
	}
	

}
