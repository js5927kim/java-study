package com.kh;

public class C_ArrayCopy {

	public static void main(String[] args) {
		
		//shallowCopy();
		DeepCopy();
		
	}
	/**
	 * 얕은 복사 : 주소값(참조값)을 복사한다
	 */
	public static void shallowCopy() {
		
		int[] origin = {1,2,3,4,5};
		System.out.println("===원본 배열 출력===");
		for(int i=0;i<origin.length;i++) {
			System.out.print(origin[i] + " ");
		}
		System.out.println();
		
		//복사본 배열 선언 -> 원본 배열의 자료형
		int[] copy;
		//원본배열 카피
		copy = origin;
		
		for(int i =0; i<copy.length;i++) {
			System.out.print(copy[i] + " ");
		}
		System.out.println();
		//복사본 배열의 세 번째 위치값을 333 으로 변경
		copy[2] = 333;
		System.out.println(copy[2]);
		System.out.println(origin[2]);
		
	}
	/**
	 * 깊은 복사 : 새로운 배열을 생성하여 원본 배열의 값을 복사하는 방식
	 */
	public static void DeepCopy() {
		
		int[] origin = {1,2,3,4,5};
		
		//복사본 배열: 배열 선언후
		int[] copy = new int[origin.length];
		
		System.out.println("===데이터 복사 전 copy 배열=== ");
		//for (자료형 변수명 : 배열명) {변수명}
		//  => 배열의 첫번째위치부터 마지막 위치까지 순차적으로 접근
		for(int data : copy) {
			System.out.print(data + " ");
		}
		System.out.println();
		
		//[1] 반복문(for) 사용하여 복사하기
		// 초기식에 선언한 변수를 인덱스로 활용
		for(int i = 0; i<origin.length; i++) {
			copy[i] = origin[i];
		}
		origin[0] = 999;
		
		System.out.println("===데이터 복사 후 copy 배열===");
		for(int data : copy) {
			System.out.print(data + " ");
		}
		System.out.println();
		for (int data : origin) {
			System.out.print(data + " ");
		}
		System.out.println();
		//System.arraycopy(원본배열명, 복사를 시작할 인덱스, 카피배열명, 복사본배열의 시작 배열명, 복사할개수);
		//System.arraycopy(origin, 0, copy, 0, origin.length);
		// => 원본 배열의 처음 위치부터 원본배열의 크기만큼 데이터 복사
		
		copy = new int[10];
		// 원본 데이터 =>[999,2,3,4,5]
		//복사 => [0,0,0,0,3,4,5,0,0,0]
		System.arraycopy(origin, 2, copy, 4, 3);
		
		System.out.println("===arraycopy로 복사");
		for(int data : copy) {
			System.out.print(data + " ");
		}
		
		
		
	}

}
