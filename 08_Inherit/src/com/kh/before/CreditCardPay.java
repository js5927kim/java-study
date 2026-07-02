package com.kh.before;

public class CreditCardPay {
	
	private String payName;
	private int payAmount;
	private String cardNumber;
	private int installment;
	
	public CreditCardPay(String payName, int payAmount, String cardNumber, int installment) {
		this.payName = payName;
		this.payAmount = payAmount;
		this.cardNumber = cardNumber;
		this.installment = installment;	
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

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public int getInstallment() {
		return installment;
	}

	public void setInstallment(int installment) {
		this.installment = installment;
	}
	
	public void processPay() {
		System.out.printf("===카드 결제 정보===\n");
		System.out.printf("결재 금액 : %d\n",payAmount);
		System.out.printf("카드 번호 : %s\n",cardNumber);
		System.out.printf("할부 개월 수 : %d\n",(installment==0?"일시불":installment+"개월"));
	}
	
}
