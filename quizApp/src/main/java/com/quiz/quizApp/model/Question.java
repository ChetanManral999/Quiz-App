package com.quiz.quizApp.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="question")
public class Question {
     @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
     private String question_title;//These should be same as the database tables column name you have given
     private String option1;
     private String option2;
     private String option3;
     private String option4;
     private String right_answer;
     private String difficulty_level;
     private String category;
}
