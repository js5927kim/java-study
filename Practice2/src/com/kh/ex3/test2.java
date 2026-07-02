package com.kh.ex3;

import java.util.Scanner;

public class test2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a,b;
		
		System.out.printf("");
		a = sc.nextInt();
		System.out.printf("");
		b = sc.nextInt();
		
		if (a==b) {
			System.out.printf("1");
		}
		else {
			System.out.println("0");
		}
		
		
		sc.close();

	}

}
