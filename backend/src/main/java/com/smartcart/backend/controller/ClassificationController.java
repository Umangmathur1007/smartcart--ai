package com.smartcart.backend.controller;

import com.smartcart.backend.dto.ClassificationResponse;
import com.smartcart.backend.model.UserEvent;
import com.smartcart.backend.service.RuleEngineService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ClassificationController {

    private final RuleEngineService ruleEngineService;

    public ClassificationController(RuleEngineService ruleEngineService) {
        this.ruleEngineService = ruleEngineService;
    }

    @PostMapping("/event")
    public ClassificationResponse addEvent(@RequestBody UserEvent event) {

        ruleEngineService.addEvent(event);

        return ruleEngineService.getClassification();
    }

    @GetMapping("/classification")
    public ClassificationResponse classification() {

        return ruleEngineService.getClassification();
    }

    @PostMapping("/reset")
    public String reset() {

        ruleEngineService.reset();

        return "Session Reset Successfully";
    }
}