package com.mindscope.assessmentService.RequestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentQuestionInboundDTO {

    @NotBlank(message = "Question text is required")
    private String questionText;

    @NotBlank(message = "Option1 is required")
    private String option1;

    @NotBlank(message = "Option2 is required")
    private String option2;

    @NotBlank(message = "Option3 is required")
    private String option3;

    @NotBlank(message = "Option4 is required")
    private String option4;

    private String selectedOption;
    private String correctOption;
}
