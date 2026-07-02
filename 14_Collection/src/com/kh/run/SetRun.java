package com.kh.run;

import java.util.HashSet;
import java.util.Set;

import com.kh.model.set.Student;

public class SetRun {

		
	// Set : 순서가 없고, 중복이 허용되지 않음
	public static void main(String[] args) {
		
		// 선언 및 생성
		Set<Student> set = new HashSet<>();
		
		// 데이터 추가
		set.add(new Student("김진석", 20, 99));
		set.add(new Student("수지", 21, 88));
		set.add(new Student("아이유", 21, 89));
		set.add(new Student("김진석", 20, 99));
		
		System.out.println("저장된 학생 수 : " + set.size());
		
		for(Student s : set) {
			System.out.println(s);
		}
		
		
	}

}
