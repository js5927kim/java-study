package com.kh.model.vo;

public class Music implements Comparable<Music>{
	
	private String title;
	private String singer;
	
	
	public Music() {
		
	}
	
	public Music(String title, String singer) {
		this.title = title;
		this.singer = singer;
	}
	
	
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	
	@Override
	public String toString() {
		return "Music [title=" + title + ", singer=" + singer + "]";
	}
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}
	

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	
	
	/*
	 * 가수명 내림차순
	 */
	@Override
	public int compareTo(Music o) {
		// 현재 객체 : this
		// 다른 객체 : 매개변수 o
		
		return o.singer.compareTo(this.singer);
		
	}

	
	
	
	
	
	
}
