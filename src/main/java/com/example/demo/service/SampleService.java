package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SampleService {

    public List<String> getAllSamples() {
        List<String> samples = new ArrayList<>();
        samples.add("Sample 1");
        samples.add("Sample 2");
        return samples;
    }

    public Object createSample(Object request) {
        // Business logic here
        return request;
    }
}
