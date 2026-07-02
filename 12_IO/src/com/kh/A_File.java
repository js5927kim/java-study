package com.kh;

import java.io.File;
import java.io.IOException;

public class A_File {
	
	public static void main(String[] args) {
		
		//method1();
		method2();
		
		
	}
	
	
	/**
	 * sample 폴도에 myDiary.txt생성하기
	 * 
	 */
	public static void method2() {
		
		File folder = new File("sample");
		File f1 = new File("sample\\myDiary.txt");
		
		if(!folder.exists()) {
			folder.mkdir();
			}
		
		if(!f1.exists()) {
			
			try {
				
				f1.createNewFile();
				
				
				
			} catch (IOException e) {
				
				e.printStackTrace();
				
			}
			
		}
		
		System.out.println("파일명 : " + f1.getName());
		System.out.println("파일경로 : " + f1.getAbsolutePath());
		System.out.println("파일용량 : " + f1.length());
		System.out.println("파일의 상위 폴더 : " + f1.getParent());
		
	}
	
	
	
	
	
	
	
	public static void method1() {
	File f1 = new File("test1.txt");
	//존재하지 않는 파일 이름만 가지고 생성
	File f2 = new File("D:\\test2.txt");
	// -> 존재하는 파일일 경우 따로 처리하는 내용 없음
	File f3 = new File("D:\\test3.txt");
	// -> 특정 경로의 존재하지 않는 파일 이름만 가지고 객체 생성
	//File f4 = new File("D:\\temp\\test4.txt");
	// => 존재하지 않는 경로의 파일 이름으로 객체 생성
	File f4_folder = new File("D:\\temp");
	File f4 = new File("D:\\temp\\test4.txt");
	
	File f5 = new File("test5.txt");
	
	try {
		f1.createNewFile();
		//프로젝트 최상위 경로에 해당 파일 생성
		f2.createNewFile();
		
		f3.createNewFile();
		// => 특정 경로(지정한 경로)에 파일을 생성
		
		//f4.createNewFile();
		// -> 존재하지 않는 경로에 파일을 생성하려고 하는 경우 예외 발생
		//	-> 폴더를 먼저 생성하고, 그 다음에 파일을 생성..
		f4_folder.mkdir();
		f4.createNewFile();
		
		// 파일이 존재하는지 확인 : exists
		System.out.println(f1.exists());
		System.out.println(f5.exists());
		System.out.println("----------------");
		// 파일인지 확인 : isFile() : boolean
		System.out.println(f4.isFile());
		System.out.println(f4_folder.isFile());
		
	} catch (IOException e) {
		
		e.printStackTrace();
	}
	
	}
	
	
	
	
	
	
}
