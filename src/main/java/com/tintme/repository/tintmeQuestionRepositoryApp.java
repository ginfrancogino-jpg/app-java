package com.tintme.repository;

import com.tintme.model.tintmeQuestion;
import com.tintme.model.tintmeQuestion.QuestionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeQuestionRepositoryApp extends JpaRepository<tintmeQuestion, Long> {

    /**
     * Trova tutte le domande per categoria
     */
    List<tintmeQuestion> findByCategory(QuestionCategory category);

    /**
     * Trova tutte le domande per materia specifica
     */
    List<tintmeQuestion> findBySubject(String subject);

    /**
     * Trova domande per categoria e materia
     */
    List<tintmeQuestion> findByCategoryAndSubject(QuestionCategory category, String subject);

    /**
     * Recupera N domande random per categoria
     */
    @Query(value = "SELECT * FROM questions WHERE category = :category ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<tintmeQuestion> findRandomByCategory(@Param("category") String category, @Param("limit") int limit);

    /**
     * Recupera N domande random per materia
     */
    @Query(value = "SELECT * FROM questions WHERE subject = :subject ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<tintmeQuestion> findRandomBySubject(@Param("subject") String subject, @Param("limit") int limit);
}
