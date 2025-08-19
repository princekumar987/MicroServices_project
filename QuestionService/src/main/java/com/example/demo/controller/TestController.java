package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/question-test")
public class TestController {
	
	
	@GetMapping
	public String test() {
		
		return "this is test controller of questionservice";
	}

}
