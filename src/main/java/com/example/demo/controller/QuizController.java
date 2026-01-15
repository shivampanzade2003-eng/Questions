package com.example.demo.controller;

import com.example.demo.model.QuizQuestion;
import com.example.demo.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    @Autowired
    private QuizService service;

    @GetMapping("/questions")
    public ResponseEntity<?> getQuestions() {
        return ResponseEntity.ok(service.getQuizForFrontend());
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitQuiz(@RequestBody Map<String, Map<Integer, String>> body) {
        return ResponseEntity.ok(service.submitAnswers(body.get("answers")));
    }

    @PostMapping("/question")
    public ResponseEntity<?> addQuestion(@RequestBody QuizQuestion q) {
        service.addQuestion(q);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
