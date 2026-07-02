package com.kh.basic;

/*
 * 클래스 구조 
 * 
 *		접근제한자 class 클래스명{
 *			//변수부 (필드부)
 *			// : 데이터를 저장할 공간을 선언하는 부분			
 *
 *			//생성자부
 *			// : 객체를 생성하기 위한 특별한 메소드를 정의하는 부분
 *			// => 데이터를 초기화하기 위한 목적으로 정의
 *
 *			//메소드부
 *			// : 기능을 정의하는 부분
 *		}
 */

public class Person {
	/*
	 * 사람 객체 설계
	 * 1) 떠오르는 것들을 나열해보기
	 * 		이름, 나이, 성별, 직업, 국적, 키
	 * 2) 필요한 항목들만 추려내가
	 * 		이름, 나이, 성별, 말하다, 울다
	 * 3) 저장할 데이터의 형태 정리하기
	 * 		이름-> String
	 * 		나이-> int
	 * 		성별-> char 'M'/'F'
	 */
	
	//----------변수부(필드부)--------------
	String name;
	int age;
	char gender;
	//-----------------------------------
	
	//--------------생성자부---------------
	//	생성자 특징 [1] 반환형 없음 [2] 생성자명은 클래스명과 동일
	public Person() {
		//기본 생성자 : 정의된 생성자가 없으면 자동으로 생성
	}
	
	public Person(String name) {
		this.name = name;
	}
	
	public Person(String name, int age, char gender) {
		this.name = name;
		this.age = age;
		this.gender = gender;
	}
	
	
	//-----------------------------------
	
	/**
	 * 소개하는 메소드
	 *  : 저장된 이름, 나이, 성별 정보를 출력
	 */
	public void introduce() {
		
		System.out.printf("%s \n",this.name);
		System.out.printf("%d \n",this.age);
		System.out.printf("%c \n",this.gender);
		
	}
	/**
	 * 말하다
	 * : 안녕하세요 출력
	 */
	public void say() {
		System.out.printf("안녕하세요 \n");
	}
	
	/**
	 * 울다
	 * : 엉엉 출력
	 */
	public void cry() {
		System.out.printf("엉엉 \n");
	}
	
	
}
