package com.kh.before;

public class PointPay {
	
	private String payName;
	private int payAmount;
	private int myPoint;
	
	
	
	
	public PointPay(String payName, int payAmount, int myPoint) {
		
		this.payName=payName;
		this.payAmount=payAmount;
		this.myPoint=myPoint;
	}

	public String getPayName() {
		return payName;
	}

	public void setPayName(String payName) {
		this.payName = payName;
	}

	public int getPayAmount() {
		return payAmount;
	}

	public void setPayAmount(int payAmount) {
		this.payAmount = payAmount;
	}

	public int getMyPoint() {
		return myPoint;
	}

	public void setMyPoint(int myPoint) {
		this.myPoint = myPoint;
	}
	
	public void processPay() {
		System.out.printf("===포인트 결제 방식===\n");
		System.out.printf("결제 금액 : %d \n",payAmount);
		System.out.printf("내 포인트 잔액 : %d \n",myPoint);
		
		//결제 금액 <포인트 결제 성공
		if(myPoint>=payAmount) {
			System.out.printf("결제성공\n");
		}
		else {
			System.out.printf("결제 실패(잔액 부족)");
		}
		
		
	}
	
	
}
