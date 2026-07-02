package com.kh.model.compare;

import java.util.Comparator;

import com.kh.model.vo.Music;

public class AscTitle implements Comparator<Music>{
	
	public int compare(Music o1, Music o2) {
		int result = o1.getTitle().compareTo(o2.getTitle());
		
		if(result==0) {
			return o1.getSinger().compareTo(o1.getSinger());
		}
		return result;
	}
	
}
