package com.msa.question.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.msa.question.model.Questions;

@Repository
public interface QuestionsRepo extends JpaRepository<Questions, Long> {

	List<Questions> findByTopicName(String topicName);
}
