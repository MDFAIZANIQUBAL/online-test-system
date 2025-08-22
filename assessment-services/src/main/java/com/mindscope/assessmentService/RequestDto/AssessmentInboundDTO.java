package com.mindscope.assessmentService.RequestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentInboundDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Technology is required")
    private String technology;

    @NotBlank(message = "Difficulty is required")
    private String difficulty;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    @NotNull(message = "End time is required")
    private LocalDateTime endTime;

    @NotNull(message = "Questions list cannot be null")
    private List<@Valid AssessmentQuestionInboundDTO> questions;
}
