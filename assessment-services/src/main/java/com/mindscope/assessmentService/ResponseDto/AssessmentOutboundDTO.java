package com.mindscope.assessmentService.ResponseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentOutboundDTO {

    private Long assessmentId;
    private Long userId;
    private String technology;
    private String difficulty;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer score;
    private String status;

    private List<AssessmentQuestionOutboundDTO> questions;
}
