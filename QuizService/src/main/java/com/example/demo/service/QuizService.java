package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Quiz;


public interface QuizService {
	
	public Quiz add(Quiz quiz);
	
	public List<Quiz> getAll();
	
	public Quiz get(Long id);


}
