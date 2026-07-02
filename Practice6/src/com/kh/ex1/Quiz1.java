package com.kh.ex1;

import java.util.Scanner;

public class Quiz1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[] i = new int[5];
		int total = 0;
		
		for(int j =0; j<i.length; j++) {
			System.out.printf("%s번 학생 점수 입력 : ",j+1);
			i[j] = sc.nextInt();
		}
		
		
		for(int j =0; j<i.length;j++) {
			total += i[j]; 
		}
		System.out.println("총합 : " + total);
		System.out.println("평균 : " + total/5);
		
		
		
	}

}
