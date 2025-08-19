package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Question;

public interface QuestionService {
	
	
	Question add(Question question);
	
	List<Question> getAll();
	
	Question get(Long id);
	
	List<Question> getQuestionsOfQuiz(Long id);

}
