package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Question;
import com.example.demo.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {
	
	private QuestionService questionService;
	
	public QuestionController(QuestionService questionService) {
		this.questionService=questionService;
	}
	
	
	//create
	
	@PostMapping
	public Question create(@RequestBody Question question) {
		
		  return questionService.add(question);
	}
	
	
	//getAll Question
	
	
	@GetMapping
	public List<Question> getAll(){
		
		return questionService.getAll();
	}
	
	
	
	
	@GetMapping("/{questionId}")
	public Question  get(@PathVariable Long questionId) {
		 
		return questionService.get(questionId);
	}
	
	
	//getall question of quiz
	
	
	@GetMapping("/quiz/{quizId}")
	public List<Question> getQuestionsOfQuiz(@PathVariable Long quizId){
			
		return questionService.getQuestionsOfQuiz(quizId);
	}
	
	

}
