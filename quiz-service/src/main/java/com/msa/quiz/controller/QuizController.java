package com.msa.quiz.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msa.quiz.model.Quiz;
import com.msa.quiz.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {

	private static final Logger LOG = LoggerFactory.getLogger(QuizController.class);

	public QuizController(QuizService quizService) {
		super();
		this.quizService = quizService;
	}

	private QuizService quizService;

	@GetMapping("get-all-quizzes")
	public ResponseEntity<List<Quiz>> getAllQuizzes() {

		LOG.info("fetch all quizzes got fired!");

		ResponseEntity<List<Quiz>> res = quizService.getAllQuizzes();

		LOG.info("data size: {}", res.getBody().size());

		return res;
	}

	@GetMapping("get/quiz-by-topic/{topic}")
	public ResponseEntity<List<Quiz>> getQuizzesByTopicName(@PathVariable String topic) {

		LOG.info("fetch topic related quizzes got fired!");

		ResponseEntity<List<Quiz>> res = quizService.getQuizzesByTopicName(topic);

		LOG.info("No of Quizzes {} for topic {}", res.getBody().size(), topic);

		return res;
	}

	@PostMapping("save/quizzes")
	public ResponseEntity<List<Quiz>> saveQuiz(@RequestBody List<Quiz> quizzes) {

		LOG.info("save quiz got fired!");

		ResponseEntity<List<Quiz>> res = quizService.saveQuiz(quizzes);

		LOG.info("Quizzes saved size: {}", res.getBody().size());

		return res;
	}
}
