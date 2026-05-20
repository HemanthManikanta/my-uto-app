package com.example.demo.controller;

import com.example.demo.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sample")
public class SampleController {

    @Autowired
    private SampleService sampleService;

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Service is healthy");
    }

    @GetMapping
    public ResponseEntity<?> getAllSamples() {
        return ResponseEntity.ok(sampleService.getAllSamples());
    }

    @PostMapping
    public ResponseEntity<?> createSample(@RequestBody Object request) {
        return ResponseEntity.ok(sampleService.createSample(request));
    }
}
