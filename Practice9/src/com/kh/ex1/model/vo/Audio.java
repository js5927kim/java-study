package com.kh.ex1.model.vo;

public class Audio implements RemoteControl{
	
	private int volume;
	
	public Audio() {
		
	}
	
	public Audio(int volume) {
		this.volume = volume;
	}
	
	public void turnOn() {
		System.out.printf("Audio를 켭니다\n");
		
	}
	
	public void turnOff() {
		System.out.printf("Audio를 끕니다\n");
	}
	
	public void setVolume(int volume) {
		if(volume>=0 && volume<=10) {
			this.volume = volume;
			System.out.printf("Audio의 불륨을 %d로 조절합니다\n", volume);
			}
			else {
				System.out.printf("0부터 10까지 설정할 수 있습니다");
			}
	}
	
	
	
	
}
