package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Quiz;
import com.example.demo.repository.QuizRepository;


@Service
public class QuizServiceImpl  implements QuizService{
	
	private QuizRepository quizRepository;
	
	
	
	public QuizServiceImpl(QuizRepository quizRepository) {
		this.quizRepository=quizRepository;
	}

	@Override
	public Quiz add(Quiz quiz) {
		
		return  quizRepository.save(quiz);
	}

	@Override
	public List<Quiz> getAll() {
		
		return quizRepository.findAll();
	}

	@Override
	public Quiz get(Long id) {
		
		return quizRepository.findById(id).orElseThrow(()->new RuntimeException("Quiz Not found"));
	}


}
