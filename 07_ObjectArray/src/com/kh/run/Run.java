package com.kh.run;


import java.util.Arrays;
import java.util.Scanner;

import com.kh.model.Student;



public class Run {
	
	/*
	 * 객체 배열 : 여러 개의 객체를 저장하여 관리하는 구조
	 * !! 주의 !!
	 * : 배열을 생성(new 클래스명[크기])한다고 해서 실제 객체를 생성하는 것이 아니라
	 * 		객체의 주소를 담을 수 있는 참조 변수만 만들어짐!(기본값:null)
	 * 
	 * - 선언 : 클래스명[] 변수명;
	 * - 할당(생성) : 변수명 : new 클래스명[크기];
	 * 
	 * -값 대입(객체 생성)
	 * 		변수명[인덱스] = new 생성자; // 생성자 ->클래스명();
	 * -초기화
	 * 		변수명 = { new 생성자, new 생성자, ...};
 	 */
	
	public static void main(String[] args) {
		// 크기가 3인 정수형 배열 선언 및 할당
		
		int[] arr = new int[3];
		
		// [1,2,3]
		
//		arr[0] = 1;
//		arr[1] = 2;
//		arr[2] = 3;
		
		for(int i=0; i<arr.length;i++) {
			arr[i] = i+1;
		}
		
		System.out.println(Arrays.toString(arr));
		System.out.println("------------------");
		// 학생 정보를담을 객체 배열 선언 및 할당
		// -학생 클래스 (Student)
		// -name:String
		// -age:int
		// -score:double
		//---------------------------
		//학생 객체 생성
		Student s1 = new Student();
		
		// 학생 배열 생성
		Student[] sArr = new Student[3];
		
		sArr[0] = new Student("김김김",20,80.5);
		sArr[1] = new Student("이이이",21,84.5);
		sArr[2] = new Student("박박박",20,90.5);
		
		
		
		sArr[2] = new Student();
		
		for (int i = 0; i<sArr.length;i++) {
			sArr[i].printInfo();
		}
		
		System.out.println();
		//값을 입력받아 학생정보 저장
		Scanner sc = new Scanner(System.in);
		
		Student[] sArr2 = new Student[2];
		
		
		//반복문을 사용하여 입력 받은 값을 배열에 저장
		
		for(int i =0; i<sArr2.length; i++) {
			
			System.out.printf("-%s번째 학생 정보 입력- \n",i);
			System.out.printf("이름 : ");
			String name = sc.next();
			System.out.printf("나이 : ");
			int age = sc.nextInt();
			System.out.printf("점수 : ");
			double score = sc.nextDouble();
			
			sArr2[i] = new Student(name,age,score);
			
			
			
		}
		
		for(int i  = 0; i<sArr2.length; i++) {
			sArr2[i].printInfo();
		}
		
		
		
		
	}
	
}
