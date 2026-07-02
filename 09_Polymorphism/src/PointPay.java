
public class PointPay extends PaymentMethod{
	
	private int myPoint;
	
	
	
	public PointPay() {
		
	}
	
	public PointPay(String payName, int payAmount, int myPoint) {
		super(payName,payAmount);
		this.myPoint=myPoint;
	}


	public int getMyPoint() {
		return myPoint;
	}

	public void setMyPoint(int myPoint) {
		this.myPoint = myPoint;
	}
	@Override
	public void processPay() {
		System.out.printf("===포인트 결제 방식===\n");
		System.out.printf("결제 금액 : %d \n",getPayAmount());
		System.out.printf("내 포인트 잔액 : %d \n",myPoint);
		
		//결제 금액 <포인트 결제 성공
		if(myPoint>=getPayAmount()) {
			System.out.printf("결제성공\n");
		}
		else {
			System.out.printf("결제 실패(잔액 부족)\n");
		}
		
		
	}
	
	
}
