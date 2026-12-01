package com.msa.quiz.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.msa.quiz.controller.QuestionServiceClient;
import com.msa.quiz.dto.Questions;
import com.msa.quiz.model.Quiz;
import com.msa.quiz.repo.QuizRepo;

@Service
public class QuizService {

	private QuizRepo quizRepo;

	private QuestionServiceClient questionServiceClient;

	public QuizService(QuizRepo quizRepo, QuestionServiceClient questionServiceClient) {
		super();
		this.quizRepo = quizRepo;
		this.questionServiceClient = questionServiceClient;
	}

	public ResponseEntity<List<Quiz>> getAllQuizzes() {

		List<Quiz> quizzes = quizRepo.findAll();

		quizzes.forEach(quiz -> quiz
				.setQuestions(questionServiceClient.getQuestionsByTopicName(quiz.getTopicName()).getBody()));

		return ResponseEntity.ok(quizzes);
	}

	public ResponseEntity<List<Quiz>> saveQuiz(List<Quiz> quizzes) {

		return ResponseEntity.ok(quizRepo.saveAll(quizzes));
	}

	public ResponseEntity<List<Quiz>> getQuizzesByTopicName(String topicName) {

		List<Quiz> quizzes = quizRepo.findByTopicName(topicName);

		List<Questions> qns = questionServiceClient.getQuestionsByTopicName(topicName).getBody();

		quizzes.forEach(quiz -> quiz.setQuestions(qns));

		return ResponseEntity.ok(quizzes);
	}

}
