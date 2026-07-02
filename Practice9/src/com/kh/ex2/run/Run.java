package com.kh.ex2.run;

import com.kh.ex2.controller.PhoneContoller;

public class Run {

	public static void main(String[] args) {
		
		PhoneContoller pc = new PhoneContoller();
		
		String[] result = pc.method();
		
		for (String r : result) {
			System.out.println(r);
		}
		
	}

}
