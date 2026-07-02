package com.kh.stock.run;

import com.kh.stock.model.Device;
import com.kh.stock.model.SmartPhone;
import com.kh.stock.model.Tablet;

public class Run {

	public static void main(String[] args) {
		
		Device[] dv = new Device[3];
		
		dv[0] = new SmartPhone("Apple", "iPhone 15", 1250000, "iOs");
		dv[1] = new SmartPhone("Samsung", "Galaxy S24", 1150000, "Android");
		dv[2] = new Tablet("Samsung", "Galaxy Tab S9", 980000, true);
		
		System.out.printf("===매장 보유 디바이스 재고 목록================== \n");
		for(int i =0 ; i<dv.length; i++) {
			System.out.printf(dv[i].getInformation());
		}
		System.out.printf("===================================");		
		
	}

}
