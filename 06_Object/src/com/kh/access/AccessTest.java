package com.kh.access;

/*
 * 접근 제한자 : 클래스 및 클래스 내부 맴버(변수, 메소드)의 접근 권한을 제한
 * 
 * 1. 클래스에 사용 가능한 접근 제한자 (2가지)
 * 		-public : 다른 패키지에서도 제한 없이 사용 가능
 * 		-default : 같은 패키지 내에서만 사용 가능
 * 
 * 2. 맴버(변수, 메소드)에 사용 가능한 접근 제한자 (4가지)
 * 		-public : 어디서든 접근 가능 (프로젝트 전체)
 * 		-protected : 같은 패키지 내, 또는 다른 패키지라도 '상속 관계'면 접근 가능
 * 		-default : 같은 패키지 내에서만 접근 가능
 * 		-private : 같은 클래스 내에서만 접근 가능
 * 
 * 접근 가능 범위
 * public > protected > default > private
 * 
 */

// 클래스 접근 제한자 : public -> 어디서나 이 클래스를 인스턴스화 할 수 있음 (객체 생성 가능)
public class AccessTest {
	//----필드부(변수부) : [접근제한자] [예약어] 자료형 변수명;
	
	public String publicField = "public 필드";
	protected String protectedField="protected 필드";
	String defaultField = "default 필드";
	private String privateField = "private 필드";
	
	public void publicMethod() {
		System.out.printf("public 메소드 \n");
	}
	
	protected void protectedMethod() {
		System.out.printf("protected 메소드 \n");
	}
	
	void defaultMethod() {
		System.out.printf("default 메소드 \n");
	}
	
	private void privateMethod() {
		System.out.printf("private 메소드 \n");
	}
	
	
}
