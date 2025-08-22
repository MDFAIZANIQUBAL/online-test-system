package com.mindscope.questionservice.controller;


import com.mindscope.questionservice.model.Question;
import com.mindscope.questionservice.model.QuestionWrapper;
import com.mindscope.questionservice.model.Response;
import com.mindscope.questionservice.service.QuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @Autowired
    Environment environment;

    

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return  questionService.addQuestion(question);
    }


    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return questionService.getScore(responses);
    }
    
    //Get questions by category and difficulty
    @GetMapping("/generateByCategoryAndDifficulty")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsForQuizByCategoryAndDifficulty(
	        @RequestParam String categoryName,
	        @RequestParam String difficulty) {
	    return questionService.getQuestionsForQuiz(categoryName, difficulty);
    }
}
