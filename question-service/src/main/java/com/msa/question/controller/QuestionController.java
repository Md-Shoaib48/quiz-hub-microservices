package com.msa.question.controller;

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

import com.msa.question.model.Questions;
import com.msa.question.service.QuestionService;

@RestController
@RequestMapping("qns")
public class QuestionController {

	private static final Logger LOG = LoggerFactory.getLogger(QuestionController.class);

	private QuestionService questionService;

	public QuestionController(QuestionService questionService) {
		super();
		this.questionService = questionService;
	}

	@GetMapping("get-all-qns")
	public ResponseEntity<List<Questions>> getAllQuestions() {

		LOG.info("fetch all qns got fired!");

		ResponseEntity<List<Questions>> res = questionService.getAllQuestions();

		LOG.info("data size: {}", res.getBody().size());

		return res;
	}

	@GetMapping("get/qns-by-topic/{topic}")
	public ResponseEntity<List<Questions>> getQuestionsByTopicName(@PathVariable String topic) {

		LOG.info("fetch topic related qns got fired!");

		ResponseEntity<List<Questions>> res = questionService.getQnsByTopicName(topic);

		LOG.info("No of Qns {} for topic {}", res.getBody().size(), topic);

		return res;
	}

	@PostMapping("save/questions")
	public ResponseEntity<List<Questions>> saveQuestion(@RequestBody List<Questions> qns) {

		LOG.info("save question got fired!");

		ResponseEntity<List<Questions>> res = questionService.saveQuestion(qns);

		LOG.info("Questions size: {}", res.getBody().size());

		return res;
	}

}
