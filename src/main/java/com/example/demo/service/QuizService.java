package com.example.demo.service;

import com.example.demo.model.QuizQuestion;
import com.example.demo.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    @Autowired
    private QuizRepository repository;

    public List<Map<String, Object>> getQuizForFrontend() {

        List<QuizQuestion> questions = repository.findAllQuestions();

        return questions.stream().map(q -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());
            map.put("options", List.of(
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD()
            ));
            return map;
        }).toList();
    }

    public Map<String, Integer> submitAnswers(Map<Integer, String> answers) {

        int score = 0;
        int total = answers.size();

        for (Map.Entry<Integer, String> entry : answers.entrySet()) {
            QuizQuestion q = repository.findById(entry.getKey());
            if (q.getCorrectOption().equalsIgnoreCase(entry.getValue())) {
                score++;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", total);
        return result;
    }

    public void addQuestion(QuizQuestion q) {
        repository.saveQuestion(q);
    }
}
