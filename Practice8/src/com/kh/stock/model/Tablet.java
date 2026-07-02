package com.kh.stock.model;

public class Tablet extends Device{
	
	private  boolean supportStylus;
	
	public Tablet() {
		
	}
	
	public Tablet(String brand, String name, int price, boolean supportStylus) {
		super(brand, name, price);
		this.supportStylus = supportStylus;
	}
	
	public String getInformation() {
		
		
		if(supportStylus==true) {
			return "[테블릿] "+ super.getInformation() + "펜 지원 여부 : 지원함\n";
		}
		else {
			return "[테블릿] "+ super.getInformation() + "펜 지원 여부 : 지원하지 않음 \n";
		}
		
	}
	
}
