package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Question;
import com.example.demo.repository.QuestionRepository;


@Service
public class QuestionServiceImpl implements QuestionService{
	
	private QuestionRepository questionRepository;
	
	public QuestionServiceImpl(QuestionRepository questionRepository) {
		this.questionRepository=questionRepository;
	}

	@Override
	public Question add(Question question) {
		
		return questionRepository.save(question);
	}

	@Override
	public List<Question> getAll() {
		
		return questionRepository.findAll();
	}

	@Override
	public Question get(Long id) {
		
		return questionRepository.findById(id).orElseThrow(()->new RuntimeException("Question Not found By This Id"));
	}

	@Override
	public List<Question> getQuestionsOfQuiz(Long id) {
		
		return questionRepository.findByQuizId(id);
	}

}
