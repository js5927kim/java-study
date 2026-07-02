package com.kh.run;

import java.util.HashMap;
import java.util.Map;

import com.kh.model.Student;

public class MapRun {

	// Map : Key-value 구조로 데이터 관리
	//		-key 값은 중복 x, value값은 중복 가능
	

	public static void main(String[] args) {
		
		Map<String, Student> map = new HashMap<>();
		
		// 데이터 추가 : put(키값, value값)
		map.put("김진석", new Student("김진석", 20, 99));
		map.put("수지", new Student("수지", 20, 88));
		map.put("아이유", new Student("아이유", 20, 87));
		
		// 데이터 조회 : get(키값) : value값
		Student s = map.get("수지");
		
		// 조회 성공 시 데이터 출력, 실해 시 "해당 데이터가 없습니다" 출력
		if(s != null) {
			System.out.println(s);
		} 
		else {
			System.out.println("해당 데이터가 없습니다");
		}
		
		
		// entrySet 사용하여 조회 -> 전체 순회
		for(Map.Entry<String, Student> entry : map.entrySet()) {
			System.out.println("Key : " + entry.getKey() + " value : " + entry.getValue());
		}
		
	}

}
