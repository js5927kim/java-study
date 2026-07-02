package com.kh.pos.view;

import java.util.Scanner;

import com.kh.pos.controller.PosController;
import com.kh.pos.model.Customer;
import com.kh.pos.model.PaymentMethod;

public class PosMenu {
	
	private PosController pc = new PosController();
	private Scanner sc = new Scanner(System.in);
	
	
	public void mainMenu() {
		Customer cus = new Customer();
		
		
		System.out.printf("--- 자가 쇼핑 pos 등록 ---\n");
		System.out.printf("고객 이름 입력 : ");
		String name = sc.next();
		System.out.printf("고객 나이 입력 : ");
		int age = sc.nextInt();
		System.out.printf("-----------------------\n");
		
		// 입력 받은 정보를 Controller의 customer 필드에 저장
		pc.insertCustomer(new Customer(name, age));
		
		
		
		while(true) {
			System.out.printf("====스마트 pos 단말기 메뉴====\n");
			System.out.printf("1. 마이페이지 (멤버십 정보)\n");
			System.out.printf("2. 전체 사용 가능 결제수단 조회\n");
			System.out.printf("3. 결제수단 검색\n");
			System.out.printf("4. 결제(구매)하기\n");
			System.out.printf("9. 시스템 종료\n");
			System.out.printf("메뉴 번호 : ");
			int num = sc.nextInt();
			
			sc.nextLine(); //버퍼 비우기 ***
			
			switch(num) {
			case 1 :
				
				//마이페이지
				Customer customer = pc.getCustomerinfo();
				System.out.println(customer);
				break;
				
			case 2 : 
				
				//전체 결제 수단 조회
				printAllMethods();
				break;
				
			case 3 :	
				
				//결제 수단 검색
				searchMethod();
				break;
				
			case 4 :
				//결제하기
				checkout();
				break;
				
			case 9 :
				
				System.out.printf("종료되었습니다");
				return;
			default:
				
				System.out.printf("올바르지 않은 번호입니다.");
			}
		}
		
	}
	
	public void printAllMethods() {
		
		PaymentMethod[] methods = pc.selectAllMethods();
		for(int i=0; i<methods.length;i++) {
			System.out.println("[" + i+"]" + methods[i]);
		}
	}
	
	public void searchMethod() {
		
		System.out.printf("검색 할 결제 수단명 입력 : ");
		String keyword = sc.nextLine();
		
		PaymentMethod[] result = pc.searchMethod(keyword);
		
		for(PaymentMethod method : result) {
			if(method != null) {
				System.out.println(method);
			}
		}
		
	}
	
	public void checkout() {
		
		System.out.printf("이용할 결제 수단 번호 선택 : ");
		int index = sc.nextInt();
		
		int result = pc.processPayment(index);
//		if (result == 0) {
//			System.out.println("[결과] 결제 성공!");
//		}
//		else if(result==1) {
//			System.out.println("[결과] 제한 연령 미달이거나, 모바일 페이 추가 보안 가이드(제한나이+3세) 기준 미달로 승인 거절되었습니다.");				
//			}
//		else if(result==2) {
//			System.out.println("[결과] 결제 성공! 캐시백 제휴 카드로 확인되어 멤버쉽 포인트 500점이 특별 적립되었습니다");
//		}
//		else {
//			System.out.println("[시스템 오류] 관리자에게 문의하세요");
//		}
		
		switch(result) {
		case 0:
			System.out.println("[결과] 결제 성공!");
			break;
		case 1:
			System.out.println("[결과] 제한 연령 미달이거나, 모바일 페이 추가 보안 가이드(제한나이+3세) 기준 미달로 승인 거절되었습니다.");
			break;
		case 2:
			System.out.println("[결과] 결제 성공! 캐시백 제휴 카드로 확인되어 멤버쉽 포인트 500점이 특별 적립되었습니다");
			break;
		default:
			System.out.println("[시스템 오류] 관리자에게 문의하세요");
			break;
		}
		
		
	}
	
	
}
