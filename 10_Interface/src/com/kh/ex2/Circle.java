package com.kh.ex2;

public class Circle implements Shape{
	
	private double r;
	
	public Circle(double r) {
		this.r = r;
	}
	
	
	public double calculateArea() {
		return Math.PI*this.r*this.r;
	}
	
}
