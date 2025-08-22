package com.mindscope.assessmentService.service;

import com.mindscope.assessmentService.RequestDto.AssessmentInboundDTO;
import com.mindscope.assessmentService.ResponseDto.AssessmentOutboundDTO;
import com.mindscope.assessmentService.ResponseDto.AssessmentQuestionOutboundDTO;
import com.mindscope.assessmentService.model.Assessment;
import com.mindscope.assessmentService.model.AssessmentQuestion;
import com.mindscope.assessmentService.repository.AssessmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssessmentService {

    @Autowired
    AssessmentRepository assessmentRepository;

    public void saveAssessment(AssessmentInboundDTO inboundDTO) {
        if (inboundDTO == null) {
            throw new RuntimeException("Assessment data cannot be null");
        }

        try {
            Assessment assessment = new Assessment();
            assessment.setUserId(inboundDTO.getUserId());
            assessment.setTechnology(inboundDTO.getTechnology());
            assessment.setDifficulty(inboundDTO.getDifficulty());
            assessment.setStartTime(inboundDTO.getStartTime());
            assessment.setEndTime(inboundDTO.getEndTime());

            List<AssessmentQuestion> questionEntities = inboundDTO.getQuestions().stream().map(q -> {
                if (q.getQuestionText() == null) {
                    throw new RuntimeException("Question text cannot be null");
                }
                AssessmentQuestion aq = new AssessmentQuestion();
                aq.setAssessment(assessment);
                aq.setQuestionText(q.getQuestionText());
                aq.setOption1(q.getOption1());
                aq.setOption2(q.getOption2());
                aq.setOption3(q.getOption3());
                aq.setOption4(q.getOption4());
                aq.setSelectedOption(q.getSelectedOption());
                aq.setCorrectOption(q.getCorrectOption());
                boolean correct = q.getSelectedOption() != null && q.getSelectedOption().equals(q.getCorrectOption());
                aq.setIsCorrect(correct);
                aq.setMarksObtained(correct ? 1 : 0);
                return aq;
            }).toList();

            assessment.setQuestions(questionEntities);
            assessment.setScore(questionEntities.stream().mapToInt(AssessmentQuestion::getMarksObtained).sum());
            assessmentRepository.save(assessment);
        } catch (Exception e) {
            throw new RuntimeException("Failed to save assessment: " + e.getMessage());
        }
    }

    public List<AssessmentOutboundDTO> getAllAssessments() {
        try {
            return assessmentRepository.findAll()
                    .stream()
                    .map(this::mapToOutboundDTO)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch all assessments: " + e.getMessage());
        }
    }

    public List<AssessmentOutboundDTO> getAssessmentsByUserId(Long userId) {
        try {
            return assessmentRepository.findByUserId(userId)
                    .stream()
                    .map(this::mapToOutboundDTO)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch assessments for userId " + userId + ": " + e.getMessage());
        }
    }

    private AssessmentOutboundDTO mapToOutboundDTO(Assessment a) {
        AssessmentOutboundDTO dto = new AssessmentOutboundDTO();
        dto.setAssessmentId(a.getAssessmentId());
        dto.setUserId(a.getUserId());
        dto.setTechnology(a.getTechnology());
        dto.setDifficulty(a.getDifficulty());
        dto.setStartTime(a.getStartTime());
        dto.setEndTime(a.getEndTime());
        dto.setScore(a.getScore());
        dto.setStatus("COMPLETED");

        dto.setQuestions(
                a.getQuestions().stream().map(q -> new AssessmentQuestionOutboundDTO(
                        q.getQuestionText(),
                        q.getOption1(),
                        q.getOption2(),
                        q.getOption3(),
                        q.getOption4(),
                        q.getSelectedOption(),
                        q.getCorrectOption(),
                        q.getIsCorrect(),
                        q.getMarksObtained()
                )).toList()
        );

        return dto;
    }

}
