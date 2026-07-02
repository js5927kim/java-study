package com.kh.ex2.model;

public class GalaxyNote9 extends SmartPhone implements Phone, Camera, CellPhone, NotePen{
	
	
	public GalaxyNote9() {
		setMaker("삼성");
	}
		
	public String makeCall() {
		return "번후를 누르고 통화버튼을 누름";
	}
	
	public String takeCall() {
		return "수신 버튼을 누름";
	}
	
	public String picture() {
		return "1200만 듀얼 카메라";
	}
	
	public String charge() {
		return "고속 충전, 고속 무선 충천";
	}
	
	public String touch() {
		return "정전식, 와콤펜 지원";
	}
	
	public boolean bluetoothPen() {
		return PEN_BUTTON;
	}
	
	
	@Override
	public String printlnfomation() {
		return String.format("갤럭시 노트9은 %s에서 만들어졌고 제원은 다음과 같다\n"
							+ "%s\n"
							+ "%s\n"
							+ "%s\n" 
							+ "%s\n" 
							+ "%s\n"
							+ "블루투스 펜 탑재 여부 : %b",
							getMaker(),
							makeCall(),
							takeCall(),
							picture(),
							charge(),
							touch(),
							bluetoothPen());
	
	
	
	}
	
}
