package com.kh.ex1.run;

import com.kh.ex1.model.vo.Audio;
import com.kh.ex1.model.vo.RemoteControl;
import com.kh.ex1.model.vo.Television;

public class Run {

	public static void main(String[] args) {
		
		//방법1
		/* 
		RemoteControl tv = new Television();
		RemoteControl audio = new Audio();
		
		tv.turnOn();
		tv.setVolume(11);
		tv.turnOff();
		System.out.printf("--------------\n");
		audio.turnOn();
		audio.setVolume(5);
		audio.turnOff();
		
		*/
		
		
		//방법2
		
		RemoteControl[] remote = new RemoteControl[2];
		remote[0] = new Television();
		remote[1] = new Audio();
		
		for(RemoteControl rc : remote) {
			rc.turnOn();
			if(rc instanceof Television) {
			rc.setVolume(7);
			}
			else if(rc instanceof Audio) {
				rc.setVolume(5);
			}
			rc.turnOff();
		}
		
	
		
		
		
		
		
		
		
		
		
	}

}
