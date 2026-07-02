

public class CreditCardPay extends PaymentMethod {
	
	private String cardNumber;
	private int installment;
	
	public CreditCardPay() {
		
	}
	
	public CreditCardPay(String payName, int payAmount, String cardNumber, int installment) {
		//[1] setter 메소드를 사용하여  부모 클래스로부터 물려받은 필드에 대입
//		setPayName(payName);
//		setPayAmount(payAmount);
		//[2] 부모 클래스의 생성자 사용(호출)
		super(payName,payAmount); //생성자를 호출할 때는 항상 첫 줄에 작성
		this.cardNumber = cardNumber;
		this.installment = installment;	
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
	
	@Override
	public void processPay() {
		System.out.printf("===카드 결제 정보===\n");
		//System.out.printf("결재 금액 : %d\n",payAmount);
		System.out.printf("결제 금액 : %d\n", getPayAmount());
		System.out.printf("카드 번호 : %s\n",cardNumber);
		//System.out.println("할부 개월 수 : "+(installment==0?"일시불":installment+"개월"));
		System.out.printf("할부 개월 수 : %s\n",(installment==0?"일시불":installment+"개월"));
	}
	
}
