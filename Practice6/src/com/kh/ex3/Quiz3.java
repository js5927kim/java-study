package com.kh.ex3;

import java.util.Arrays;

public class Quiz3 {

	public static void main(String[] args) {

		int[] arr = new int[10];

		for (int i = 0; i < arr.length; i++) {
			int random = (int) ((Math.random() * 100) + 1);
			arr[i] += random;
		}
		
		System.out.println("정렬 전 : " + Arrays.toString(arr));
		
		for (int i = 0; i < arr.length-1; i++) {
			int j = arr[i];
			int k = arr[i+1];
			if(arr[i]<arr[i+1]) {
				arr[i] = j;
				arr[i+1] =k;
				
			}
		}
		System.out.println("정렬 후 : " + Arrays.toString(arr));

	}

}
