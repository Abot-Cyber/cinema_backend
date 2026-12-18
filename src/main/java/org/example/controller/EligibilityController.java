package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.EligibilityRequest;
import org.example.dto.EligibilityResponse;
import org.example.service.EligibilityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/eligibility")
public class EligibilityController {
    private final EligibilityService eligibilityService;
    public EligibilityController(EligibilityService eligibilityService) {
        this.eligibilityService = eligibilityService;
    }
    @PostMapping
    public EligibilityResponse check(@Valid @RequestBody EligibilityRequest request){
        return eligibilityService.check(request);
    }

}
