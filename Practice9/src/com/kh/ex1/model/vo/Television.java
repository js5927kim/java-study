package com.kh.ex1.model.vo;

public class Television implements RemoteControl{
	
	private int volume;
	
	public Television() {
		
	}
	
	public Television(int volume) {
		this.volume = volume;
	}
	
	public void turnOn() {
		System.out.printf("Tv를 켭니다\n");
	}
	
	public void turnOff() {
		System.out.printf("Tv를 끕니다\n");
	}
	
	public void setVolume(int volume) {
		
		if(volume>=0 && volume<=10) {
			this.volume = volume;
			System.out.printf("Tv의 불륨을 %d로 조절합니다\n", volume);
		}
		else {
			System.out.printf("0부터 10까지 설정할 수 있습니다\n");
		}
	}
	
	
}
