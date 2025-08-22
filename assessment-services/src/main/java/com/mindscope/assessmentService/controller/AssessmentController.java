package com.mindscope.assessmentService.controller;

import com.mindscope.assessmentService.RequestDto.AssessmentInboundDTO;
import com.mindscope.assessmentService.ResponseDto.AssessmentOutboundDTO;
import com.mindscope.assessmentService.service.AssessmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/assessment")
public class AssessmentController {

    @Autowired
    AssessmentService assessmentService;


    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submitAssessment(
            @Valid @RequestBody AssessmentInboundDTO inboundDTO) {

        assessmentService.saveAssessment(inboundDTO);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Assessment saved successfully!");
        response.put("data", inboundDTO); // optional: you can remove this if you don’t want to echo back

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAssessmentsByUser")
    public ResponseEntity<Map<String, Object>> getAllAssessments(@RequestParam Long userId) {
        List<AssessmentOutboundDTO> assessments = assessmentService.getAssessmentsByUserId(userId);

        Map<String, Object> response = new HashMap<>();
        if (assessments.isEmpty()) {
            response.put("message", "No assessments found");
            response.put("data", Collections.emptyList());
            return ResponseEntity.ok(response);
        }

        response.put("message", "Assessments fetched successfully");
        response.put("data", assessments);
        return ResponseEntity.ok(response);
    }



    @GetMapping("/getAllAssessments")
    public ResponseEntity<Map<String, Object>> getAllAssessmentsForAdmin() {
        List<AssessmentOutboundDTO> assessments = assessmentService.getAllAssessments();

        Map<String, Object> response = new HashMap<>();
        if (assessments.isEmpty()) {
            response.put("message", "No assessments found");
            response.put("data", Collections.emptyList());
            return ResponseEntity.ok(response);
        }

        response.put("message", "Assessments fetched successfully");
        response.put("data", assessments);
        return ResponseEntity.ok(response);
    }


}
