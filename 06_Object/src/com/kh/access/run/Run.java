package com.kh.access.run;

import com.kh.access.AccessTest;

public class Run {

	public static void main(String[] args) {
		//AccessTest 객체 생성
		
		AccessTest test = new AccessTest();
		
		System.out.printf("%s \n",test.publicField);
		test.publicMethod();
		
		
		//public 빼고는 접근 불가
//		System.out.printf("%s \n",test.protectedField);
//		test.protectedMethod();
		
//		String str = test.defaultField;
//		test.defaultMethod();
		
//		String str2 = test.privateField;
//		test.privateField();
		
		
	}

}
