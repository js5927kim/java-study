package com.kh.pos.model;

public class PaymentMethod {
	
	protected String name;
	protected int minAge;
	protected int transactionlimit;
	
	public PaymentMethod() {
		
	}
	
	public PaymentMethod(String name, int minAge, int transactionLimit) {
		this.name = name;
		this.minAge = minAge;
		this.transactionlimit = transactionLimit;
	}
	
	// Controller 에서 name의 값을 확인하기 위해 메소드 추가
	public String getName() {
		return name;
	}
	
	public int getMinAge() {
		return minAge;
	}
	
	
	public String toString() {
		return String.format("%s, 제한연령 : %d세, 한도 : %d원", name, minAge, transactionlimit);
	}
	
}
