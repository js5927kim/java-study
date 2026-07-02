package com.kh.controller;

import java.util.List;

import com.kh.model.Game;
import com.kh.model.dao.GameDAO;

public class GameController {
	
	private GameDAO dao = new GameDAO();
	
	public boolean add(String name, String maker, String genre) {
		Game game = new Game(name, maker, genre);
		return dao.insert(game);
	}
	
	public Game search(String name) {
		return dao.search(name);
	}
	
	public List<Game> selectAll(){
		return dao.selectAll();
	}
	
	public boolean delete(String name) {
		return dao.delete(name);
	}
	
	public Game update(String name, Game game) {
		return dao.update(name, game);
	}
	
	public void save() {
		dao.save();
	}
	
	public void load() {
		dao.load();
	}
	
	
	
		

	
}
