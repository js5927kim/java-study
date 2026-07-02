package com.kh.model.dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.kh.model.Game;

public class GameDAO {
	
	private List<Game> games = new ArrayList<>();
	private static final String FILE_PATH = "games.txt";
	
	
	public boolean insert(Game game) {
		
		
		for(Game g : games) {
			if(g.getName().equals(game.getName())) {
				return false;
			}
		}
		games.add(game);
		return true;
		
		
		
	}
	
	public Game search(String name) {
		for (Game game : games) {
			if(game.getName().equals(name)) {
				return game;
			}
		}
		return null;
	}
	
	
	public List<Game> selectAll(){
		return games;
	}
	
	public Game update(String name, Game game) {
		
		for(int i = 0; i<games.size(); i++) {
			
			Game g = games.get(i);
			if(g.getName().equals(name)) {
				games.set(i, game);
				return game;
			}
			
		}
		return null;
		
		
	}
	
	public boolean delete(String name) {
		
		for (int i =0; i<games.size(); i++) {
			if(games.get(i).getName().equals(name)) {
				games.remove(i);
				return true;
			}
			
		}
		return false;
		
	}
	
	public void save() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))){
			
			for (Game g: games) {
				bw.write(g.getName() + "," + g.getMaker() + "," + g.getGenre());
				bw.newLine();
			}
			
		}
		catch(IOException e) {
			System.out.println("파일 저장 오류");
		}
	}
	
	public void load() {
		
		games.clear();
		
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))){
			
			String line;
			
			while ((line = br.readLine()) != null) {
				
				String[] file = line.split(",", -1);
				if(file.length<3) {
					continue;
				}
				
				Game game = new Game(file[0], file[1], file[2]);
				games.add(game);
				
			}
			
		}
		catch (IOException e) {
			
		}
		
	}
	

}
