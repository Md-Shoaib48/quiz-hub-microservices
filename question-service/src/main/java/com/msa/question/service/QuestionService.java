package com.msa.question.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.msa.question.model.Questions;
import com.msa.question.repo.QuestionsRepo;

@Service
public class QuestionService {

	private QuestionsRepo questionsRepo;

	public QuestionService(QuestionsRepo questionsRepo) {
		super();
		this.questionsRepo = questionsRepo;
	}

	public ResponseEntity<List<Questions>> getAllQuestions() {

		return ResponseEntity.ok(questionsRepo.findAll());
	}

	public ResponseEntity<List<Questions>> saveQuestion(List<Questions> qns) {

		return ResponseEntity.ok(questionsRepo.saveAll(qns));
	}

	public ResponseEntity<List<Questions>> getQnsByTopicName(String topicName) {

		return ResponseEntity.ok(questionsRepo.findByTopicName(topicName));
	}

}
