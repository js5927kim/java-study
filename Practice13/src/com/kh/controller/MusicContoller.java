package com.kh.controller;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.kh.model.compare.AscTitle;
import com.kh.model.vo.Music;

public class MusicContoller {
	
	private List<Music> list = new ArrayList<>();
	
	private final String FILE_NAME = "musiclist.txt";
	
	public MusicContoller() {
		
		// 프로그램이 처음 실행되었을 때 (현재 객체가 생성되었을 때)
		// 파일에 저장된 내용을 읽어와서 리스트에 추가
		fileLoad();
		
	}
	
	
	
	private void fileLoad() {
		
		// 입력용 스트림
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
			
			String content;
			while ((content = br.readLine()) !=null) {
				
				if(content.contains("/")) {
					// "/"를 기준으로 문자열을 쪼개기 => split : String[]
					String[] datas = content.split("/"); // ["가수명", "곡명"]
					
					addList(new Music(datas[1], datas[0]));
				}
				
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}



	// 리스트 새로운 곡 추가하고 1을 반환
	public int addList(Music music) {
		list.add(music);
		return 1;
		
	}
	// 리스트 첫 번째 위치에 곡을 추가 하고 1을 반환
	public int addAtZero(Music music) {
		list.add(0, music);
		return 1;
	}
	
	public List<Music> printAll() {
		return list;
	}
	
	public Music searchMusic(String title) {
		
		for(Music m : list) {
			if(m.getTitle().equals(title)) {
				return m;
			}
		}
		return null;
		
	}
	
	public Music removeMusic(String title) {
		
		
		for(int i =0; i < list.size(); i++) {
			if(list.get(i).getTitle().equals(title)) {
				return list.remove(i);
			}
		}
		return null;
	}
	
	public Music setMusic(String title, Music music) {
		
		for(int i =0; i < list.size(); i++) {
			
			Music m = list.get(i);
			if(m.getTitle().equals(title)) {
				/*
				list.remove(i);
				list.add(i,music);
				*/
				
				return list.set(i, music); //해당인덱스의 값을 변경
				//return m;
			}
		}
		return null;
		
	}
	
	
	public int ascTitle() {
		
		Collections.sort(list, new AscTitle());
		return 1;
		
	}
	
	public int descSinger() {
		Collections.sort(list);
		return 1;
	}
	
	// 현재까지 등록된 전체 곡 목록을 파일에 저장
	public int fileSave() {
		
		// 출력용 스트림
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("musiclist.txt"))){
			
			// {가수명}/{곡명}
			for(Music m : list) {
				
				String data = m.getSinger() + "/" + m.getTitle() + "\n";
				
				bw.write(data);
				bw.flush();
				
			}
			
		} catch(IOException e) {
			e.printStackTrace();
			return 0;
		}
		return 1;
		
	}
	
	
}
