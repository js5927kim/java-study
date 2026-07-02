package com.kh.ex2;

public class Rectangle implements Shape{
	
	private double g,s;
	
	public Rectangle(double g, double s) {
		
		this.g = g;
		this.s = s;
		
	}
	
	public double calculateArea() {
		return g*s;
	}
	
}
