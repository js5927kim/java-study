package com.kh.ex2;

public class NotEnoughBalanceExeption extends Exception {
	
	private int balance;
	private int withdrawalAmount;
	
	public NotEnoughBalanceExeption(String message, int balance, int withdrawalAmount) {
		
		super(message);
		this.balance = balance;
		this.withdrawalAmount = withdrawalAmount;
		
		
	}
	
	/**
	 * 부족한 금액을 반환하는 메소드
	 * @return balance
	 */
	public int getShortfallAmount() {
		return withdrawalAmount - balance;
		
	}
	
	public int getBalance() {
		return 0;
	}
	
}
