package com.kh.basic;

public class Run {
	/*
	 * 객체 생성 및 사용법
	 * 
	 * 
	 * 		- 번수 선언 (참조 변수 공간 확보)
	 * 			클래스명 변수명;
	 * 
	 * 		= 객체 생성 및 할당 (메모리에 실제 객체를 올리고 주소를 연결
	 * 
	 * 생성자 활용참고
	 * 기본 생성자 사용 -> 멤버 변수 값을 나중에 하나하나 저장
	 * 매개변수가 있는 생성자를 사용 -> 객체를 만들어서 동시에 특정 값을 바로 저장
	 */
	
	
	public static void main(String[] args) {
		
		int n1;
	//정수형 변수 : 10, 20
		char ch;
		//내 정보를 담을 변수 : 이름, 나이, 성별
		
		Person p1;
		
		p1 = new Person();
		
		// 이름, 나이, 성별에 값을 저장
		p1.name = "김김김";
		p1.age = 20;
		p1.gender = 'F';
		
		p1.introduce();
		
		//System.out.println("------짝꿍 정보--------");
		//선언과 생성을 동시에
		//Person p2 = new Person("이우진");
		
		//p2.introduce();
		//p2.age = 21;
		//p2.gender = 'F';
		//p2.introduce();
		
		
		// 모든 정보를 객체 생성 시 저장 => 매개변수 3개인 생성자 사용!
		// ->> 좋아하는 연예인 정보 담아서 생성!
		
		Person p3 = new Person("노정의", 26,'F');
		
		p3.introduce();
		
		
		
	}
	
	
	
}
