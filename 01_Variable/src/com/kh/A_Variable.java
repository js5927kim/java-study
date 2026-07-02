package com.kh;

public class A_Variable {

	public static void main(String[] args) {
		
		
		//method1();
		method2();
		
		
		
	}
	
	public static void method2() {
		
		System.out.println("method2() start .....");
		
		//1. 논리형 (boolean) : true or false 를 저장하는 자료형 
		boolean isTrue = true;
		boolean isFalse = false;
		
		System.out.println("isTrue의 값 : " + isTrue);

		isFalse = -10 > 2 + 3;
		System.out.println("-10 > 2 + 3 의 결과 : " + isFalse);
		
		
		//-------------------------------------------------
		//2. 숫자 (정수, 실수)
		//2-1) 정수 : 딱 떨어지는 수 (소수점 포함 x)
		//	   byte(1B) / short(2B) / int(4B) / long(8B)
		
		// byte 자료형 변수 bNum을 선언하고 저장할 수 있는 범위 내의 최소값 대입(저장)
		
		byte bNum = -128;  //-128 ~ 127
		
		//2-2) 실수 : 소숫점이 포함된 숫자
		// 	   float(4B) / double (8B)
		
		//float 자료형 변수 fNum에 0.0저장
		
		 float fNum = 0.0f;  //0.0 -> double
		 
		 double dNum;
		 dNum = 0.0;
		 //============================================
		 
		 //3. 문자 char String
		 //3-2) 문자 : char(2B)
		 
		 char ch = 'a';
		 char ch1 = '김';
		 
		 //3-2) 문자열 : String (참조자료형)
		 
		 String str;
		 
		 str = "안녕하세요";
		 
		 System.out.println(str.length());
		 //=============================================
		 
		 
		 //상수  : 고정된 값, 변하지 않는 값을 저장하느 공간(변수)
		 
		 final int MAX_USERS;
		 MAX_USERS = 24;
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		
		
		
		
		
		
		
	}
	
	
	public static void method1() {
		
		//월급 = 시급 * 근무시간 * 근무일수
		// 출력형식 : xxx : 0000원
		// 2026년 최저시급 : 10320원
		
		//시급 + 200원
		System.out.println("홍길동 :" + 10320*8*5 + "원");
		System.out.println("아이유 :" + 10320*6*5 + "원");
		System.out.println("나루토 :" + 10320*10*3 + "원");
		System.out.println("짱구 :" + 10320*4*7 + "원");
		System.out.println("루피 :" + 10320*6*10 + "원");
		System.out.println("=================================");
		
		
		// 변수를 사용하여 시급에 대한 값을 관리
		
		int minWage = 10320;
		
		System.out.printf("홍길동 : %d원 \n", minWage*8*5);
		System.out.printf("아이유 : %d원 \n", minWage*6*5);
		System.out.printf("나루토 : %d원 \n", minWage*10*3);
		System.out.printf("짱구 : %d원 \n", minWage*4*7);
		System.out.printf("루피 : %d원 \n", minWage*6*10);
		
		
		
		
	}

}
