package com.kh.run;

import java.util.List;

import com.kh.model.sort.Student;

import java.util.ArrayList;
import java.util.Collections;

public class ListRun {
	
	//List : 순서가 있고, 중복 허용
	public static void main(String[] args) {
		
		// 선언 및 생성
		List<Student> list = new ArrayList<>();
		
		// 데이터 추가 (학생)
		list.add(new Student("김진석", 20, 99));
		list.add(new Student("수지" ,20, 86));
		list.add(new Student("아이유",20, 87));
		
		System.out.println("현재 저장된 학생 수 : "+list.size());
		
		for(int i = 0; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		
		
		list.remove(0);
		
		System.out.println("현재 저장된 학생 수 : "+list.size());
		
		for(Student s : list) {
			System.out.println(s);
		}
		
		
		System.out.println("점수 내림차순으로 정렬=====");
		// 데이터 정렬
		Collections.sort(list);
		for(Student s : list) {
			System.out.println(s);
		}
		
	}

}
