package com.kh.access;

public class Run {

	public static void main(String[] args) {
		
		//AccessTest 객체 생성 및 할당
		AccessTest test = new AccessTest();
		
		String pf = test.publicField;
		System.out.printf("%s \n", pf);
		
		test.publicMethod();
		
		//protected 멤버 => protectedField (변수), protectedMethod (메소드)
		String ptf = test.protectedField;
		System.out.printf("%s \n", ptf);
		
		test.protectedMethod();
		
		
		// default 멤버 -> defaultField (변수), defaultMethod (메소드)

		System.out.printf("%s \n",test.defaultField);
		
		test.defaultMethod();
		
		//private 멤버 -> privateField (변수), privateMethod(메소드)
//		System.out.printf("%s \n",test.privateField);
//		
//		test.privateMethod();
		
		
	}

}
