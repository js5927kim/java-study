package com.kh.view;

import java.util.Scanner;

import com.kh.controller.FileController;

public class FileMenu {

	private Scanner sc = new Scanner(System.in);
	private FileController fc = new FileController();
	
	public void mainMenu() {
		
		while(true) {
			System.out.println("****** MY Note ******");
			System.out.println("1. 노트 새로 만들기"); //fileSave
			System.out.println("2. 노트 열기"); //fileOpen
			System.out.println("3. 노트 수정"); //fileEdit
			System.out.println("9. 끝내기"); 
			System.out.printf("번호 입력 : ");
			int i = sc.nextInt();
			sc.nextLine();
			
			switch(i) {
			
			case 1:
				
				fileSave();
				break;
				
			case 2:
				
				fileOpen();
				break;
				
			case 3:
				
				fileEdit();
				break;
				
			case 9:
				
				System.out.println("프로그램을 종료합니다");
				return;
				
			default :
				
				System.out.println("올바른 숫자를 입력해주세요");
				 continue;
			}
			
			
		}
		
		
	}
	
	public void fileSave() {
		
		String contents = "";
		while(true) {
			System.out.println("파일에 저장할 내용을 입력하세요.");
			System.out.println("ex끝it 이라고 입력하면 종료됩니다.");
			System.out.printf("내용 : ");
			String value = sc.nextLine();
			
			if(value.equals("ex끝it")) {
				break;
			}
			
			contents += value + "\n";
		}
		
		while(true) {
		System.out.print("저장할 파일 명을 입력해주세요(ex myFile.txt) : ");
		String fileName = sc.nextLine();
		
		if(fc.checkName(fileName)) {
				System.out.printf("이미 존재하는 파일입니다. 덮어쓰시겠습니까?(y/n)");
				char yn = sc.nextLine().charAt(0);
			
				if(yn=='n' || yn=='N') {
					continue;
				}
				else if(yn=='y' || yn =='Y') {
				
				}
				
			}
			fc.fileSave(fileName, contents);
			break;
		
		}
		
	}
	
	public void fileOpen() {
		
		System.out.printf("열 파일명 : ");
		String fileName = sc.nextLine();
		
		if(fc.checkName(fileName)==true) {
			System.out.println(fc.fileOpen(fileName)); 
		}
		else {
			System.out.println("없는 파일입니다");
		}
		
		
	}
	
	public void fileEdit() {
		System.out.printf("수정할 파일 명 : ");
		String fileName = sc.nextLine();
		
		if(!fc.checkName(fileName)) {
			System.out.println("없는 파일입니다.");
		}
		else {
			String contents = "";
			while(true) {
				System.out.println("파일에 저장할 내용을 입력하세요.");
				System.out.println("ex끝it 이라고 입력하면 종료됩니다.");
				System.out.printf("내용 : ");
				String value = sc.nextLine();
				
				if(value.equals("ex끝it")) {
					break;
				}
				
				contents += value + "\n";
			}
			
			fc.fileEdit(fileName, contents);
			
		}
		
		
	}
	
}
