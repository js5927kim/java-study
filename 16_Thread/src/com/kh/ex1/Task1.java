package com.kh.ex1;

// Thread 생성 방법 
// [1] Runnable 인터페이스 구현
public class Task1 implements Runnable{

	@Override
	public void run() {
		String threadName = Thread.currentThread().getName();
		System.out.println(threadName + "실행중!!!");
	}

	
	
}
