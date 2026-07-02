package com.kh;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class F_DateTime {

	public static void main(String[] args) {
		
		//test1();
		test2();
		
	}
	
	//LocalDate, LocalTime
	public static void test1() {
		// 1) LocalDate : 날짜만 관리
		LocalDate today = LocalDate.now();
		System.out.println(today);  //기본 포맷 : yyyy-MM-dd
		
		// * 특정일에 대한 데이터로 생성 : LocalDate.of(연도, 월, 일)
		// 개강일로 지정하여 생성
		LocalDate date1 = LocalDate.of(2026, 6, 11);
		System.out.println(date1);
		// -> Date와 달리, 연도와 월에 대해 별도의 계산이 필요 없음
		
		// 2) LocalTime : 시간만 관리
		LocalTime now = LocalTime.now();
		System.out.println(now);	// 기본 포맷 : hh:mm:ss.sss
		
		// 3) DateTimeFormatter : 형식 지정 클래스
		String pattern = "yyyy년 MM월 dd일";
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		
		//날짜객체.format(형식지정객체)
		System.out.println(today.format(formatter));
		System.out.println(date1.format(formatter));
		
	}
	
	//LocalDateTime
	public static void test2() {
		
		//LocalDateTime : 날짜와 시간 통합 관리
		LocalDateTime today = LocalDateTime.now();
		System.out.println(today); //yyyy-MM-ddThh:mm:ss.ssss
		
		// * 월 정보 반환 : getMoth(), getMonthValue()
		System.out.println(today.getMonth());	// 영문으로 월 반환
		System.out.println(today.getMonthValue());	// 숫자로 월 반환
		
		// * 일 정보 반환 : getDayOfMonth(), getDayOfYear()
		System.out.println(today.getDayOfMonth());	// 한달 중 몇번째 날인지 반환
		System.out.println(today.getDayOfYear());	// 일년 중 몇번째 날인지 반환
		
		// 올해는 며칠이 남았는지?
		//	-> 윤년? today.tolocalDate().isLeapYear()
		int totalDays = today.toLocalDate().isLeapYear() ? 366 : 365;
		System.out.println("올해 남은 일수... " + (totalDays = today.getDayOfYear()));
		
		// * 시 정보 반환 : getHour()
		System.out.println(today.getHour());	// 24시간제로 계산됨
		
		// 퇴근 시간까지 얼마나 남았는지 ? 18시  - 현재 시간
		int remindTime = 18- today.getHour();
		if(remindTime > 0) {
		System.out.println("퇴근까지 남은 시간 : " + remindTime);
		} else {
			System.out.printf("퇴근");
		}
		
		
		// * 형식 지정 : DateTimeFormatter
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
		
		System.out.println(today.format(formatter));
		
		
	}

}
