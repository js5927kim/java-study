package com.kh;

public class D_MatrixArray {

	/*
	 * 2차원 배열 : 배열 안에 배열
	 *  같은 자료형으로 구성된 1차원 배열의 묶음
	 *  
	 *  2차원 배열은 할당된 공간마다 인덱스 번호를 두 개 부여
	 *    : 앞의 인덱스는 행의 인덱스(몇 번째 1차원 배열인지)
	 *      뒤의 인덱스는 열의 인덱스(1차원 배열에서 몇 번째 위치의 데이터인지)
	 *      
	 * 선언     
	 * 자료형[][] 변수명;
	 * 
	 * 할당
	 * 변수명 = new 자료형[행크기][열크기];
	 * -> 행크기 : 1차원 배열의 개수 
	 * -> 열크기 : 1차원 배열의 크기 (생략 가능 -> 가변 길이의 1차원 배열 할당)
	 * 
	 * 선언 및 할당
	 * 자료형[][] 변수명 = new 자료형[행크기][열크기];
	 * 
	 * 값 대입
	 * 변수명[행의 인덱스][열의 인덱스] = 값;
	 * ->행 인덱스 : 몇 번째 1차원 배열인지
	 * ->열 인덱스 : 1차원 배열에서 몇 번째 위치인지
	 * 
	 * 초기화
	 * 자료형[][] 변수명 = {1차원 배열,......};
	 * 자료형[][] 변수명 = {{값, 값, 값}, {값, 값, 값}, ...};
	 */
	
	public static void main(String[] args) {
		
		//method1();
		method2();
		
	}
	
	public static void method1() {
		
		//정수형 2차원 배열 선언
		int[][] arr;
		arr = new int[3][];
		//크기가 4인 1차원 배열 3개 묶음 
		//arr = new int[3][4];
		/*
		arr[0] = new int[4];
		arr[1] = new int[4];
		*/
		for(int i = 0; i<arr.length;i++) {
			arr[i] = new int[4];
		}
		
		for(int i1=0; i1<arr.length; i1++) {
			
			for(int i2=0; i2<arr[i1].length; i2++) {
				System.out.print(arr[i1][i2] + " ");
			}
			
			System.out.println();
		}
		// 값 대입
		// 초기화 
		
		int[][] arr2 = {
				{1,2,3,4},
				{5,6,7,8},
				{9,10,11,12}
				};
		System.out.println(arr2[1][2]);
	
		
	}
	
	public static void method2() {
		/*
		 * 아래 문자열 데이터를 저장할 2차원 배열을 선언 및 생성하고
		 * 각 위치에 값을 대입
		 * "(0행 0열)""(0행 1열)""(0행 2열)"
		 * "(1행 0열)""(1행 1열)""(1행 1열)"
		 * "(2행 0열)""(2행 1열)""(2행 1열)"
		 * 
		 * 데이터가 어떤 타입인지
		 * 몇개의 행이 있는지
		 * 한 행에 몇 개의 데이터를 저장할 것인가
		 */
		
		String[][] arr = new String[3][3];
		
		for(int i =0; i<arr.length; i++) {
			for(int j = 0; j<arr.length; j++) {
				arr[i][j] = "("+i+"행 "+j+"열)";
			}
			
			
		}
		
		for(int i  = 0; i<arr.length; i++) {
			for(int j = 0; j<arr.length; j++) {
				System.out.print(arr[i][j]);
			}
			System.out.println();
			
			
		}
		
		
		
	}
	

}
