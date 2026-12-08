package com.HarshQuiz.quizapp.dao;

import com.HarshQuiz.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
