package com.mindscope.questionservice.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mindscope.questionservice.model.Question;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    //get questions by CATEGORY + DIFFICULTY
    @Query(value = "SELECT * FROM question q WHERE q.category = :category AND q.difficultylevel = :difficulty ORDER BY RAND() LIMIT 5", nativeQuery = true)
    List<Question> findRandomQuestionsByCategoryAndDifficulty(String category, String difficulty);

    
}
