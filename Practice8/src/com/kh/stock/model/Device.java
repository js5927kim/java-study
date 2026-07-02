package com.kh.stock.model;


public class Device {
	
	protected String brand;
	protected String name;
	protected int price;
	
	public Device(){
		super();
	}
	
	public Device(String brand, String name, int price) {
		super();
		this.brand = brand;
		this.name = name;
		this.price =price;
		
		
	}
	
	public String getInformation() {
		
		
		return String.format("브랜드 : %s, 제품명 : %s, 가격 : %d원 | ",brand,name,price);
		
		
		
		
	}
		
	
	
	
}
