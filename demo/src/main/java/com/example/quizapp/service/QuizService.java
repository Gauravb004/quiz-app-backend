package com.example.quizapp.service;

import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuizRepository repository;

    public QuizService(QuizRepository repository) {
        this.repository = repository;
    }
    public void addQuestion(QuizQuestion question) {
        repository.save(question);
    }
    public List<Map<String, Object>> getAllQuestionsForFrontend() {
        List<QuizQuestion> questions = repository.findAll();
        List<Map<String, Object>> sanitizedQuestions = new ArrayList<>();

        for (QuizQuestion q : questions) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());

            List<String> options = new ArrayList<>();
            options.add(q.getOptionA());
            options.add(q.getOptionB());
            options.add(q.getOptionC());
            options.add(q.getOptionD());
            map.put("options", options);

            sanitizedQuestions.add(map);
        }
        return sanitizedQuestions;
    }
    public Map<String, Integer> calculateScore(Map<String, String> submittedAnswers) {
        List<QuizQuestion> allQuestions = repository.findAll();
        int score = 0;

        Map<Integer, String> keyMap = new HashMap<>();
        for (QuizQuestion q : allQuestions) {
            keyMap.put(q.getId(), q.getCorrectOption());
        }

        for (Map.Entry<String, String> entry : submittedAnswers.entrySet()) {
            int questionId = Integer.parseInt(entry.getKey());
            String userAnswer = entry.getValue();

            if (keyMap.containsKey(questionId)) {
                String correctAnswer = keyMap.get(questionId);
                if (correctAnswer.equalsIgnoreCase(userAnswer)) {
                    score++;
                }
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", allQuestions.size());
        return result;
    }
}