package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Quiz;
import com.example.demo.service.QuestionClient;
import com.example.demo.service.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	
	private QuizService quizService;
	
	private QuestionClient questionClient;
	
	public QuizController (QuizService quizService,QuestionClient questionClient) {
		this.quizService=quizService;
		this.questionClient =questionClient;
	}
	
	
	
	@PostMapping
	public Quiz create(@RequestBody Quiz quiz) {
		
		return quizService.add(quiz);
	}
	
	
	@GetMapping
	public List<Quiz> getAll(){
		
		List<Quiz> quizez=quizService.getAll();
		
		List<Quiz>newQuizList=quizez.stream().map(quiz->{
			 quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
			 return quiz;
		}).collect(Collectors.toList());
		
		return newQuizList;
	}
	
	
	@GetMapping("/{id}")
	public Quiz  get(@PathVariable Long id) {
		
		Quiz quiz=quizService.get(id);
	    quiz.setQuestions(questionClient.getQuestionOfQuiz(quiz.getId()));
	    return quiz;
	}
	

}
