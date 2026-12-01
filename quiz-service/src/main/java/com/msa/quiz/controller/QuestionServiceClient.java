package com.msa.quiz.controller;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.msa.quiz.dto.Questions;

//@FeignClient(url = "localhost:9091/questions", path = "qns", name = "QN-SERVICE")
@FeignClient(name = "QUESTION-SERVICE", path = "/questions/qns")
//	`path` attribute -> contains context path of that service and also the common mapping 
//  that we have in the controller. While using SERVICE-ID we must and should specify
//	the context path of that service.
public interface QuestionServiceClient {

	@GetMapping("get/qns-by-topic/{topic}")
	public ResponseEntity<List<Questions>> getQuestionsByTopicName(@PathVariable String topic);

}
