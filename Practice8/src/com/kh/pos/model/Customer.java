package com.kh.pos.model;

public class Customer {
	
	private String name;
	private int age;
	private int points;
	
	
	
	public Customer() {
		
	}
	
	public Customer(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public int getPoints() {
		return points;
	}
	public void setPoints(int points) {
		this.points = points;
	}
	public int getAge() {
		return age;
	}
	public String getName() {
		return name;
	}
	
	public String toString() {
			
		return String.format("이름 : %s, 나이 : %d, 포인트 : %d \n", name,age, points);
		
	}
	
	
	
	
}
