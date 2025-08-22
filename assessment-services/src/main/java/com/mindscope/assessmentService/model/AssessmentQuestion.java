package com.mindscope.assessmentService.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "assessment_questions")
public class AssessmentQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_id", nullable = false)
    private Assessment assessment;

    // Instead of FK, store question details directly
    private String questionText;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    private String selectedOption;
    private String correctOption;

    private Boolean isCorrect;
    private Integer marksObtained;
}
