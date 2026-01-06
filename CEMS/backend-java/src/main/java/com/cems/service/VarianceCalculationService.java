package com.cems.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VarianceCalculationService {
    
    private static final double VARIANCE_THRESHOLD = 10.0; // 10%
    
    public double calculateVariance(List<Double> scores) {
        if (scores == null || scores.isEmpty() || scores.size() == 1) {
            return 0.0;
        }
        
        double mean = scores.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        double variance = scores.stream()
                .mapToDouble(score -> Math.pow(score - mean, 2))
                .average()
                .orElse(0.0);
        
        return variance;
    }
    
    public double calculateStandardDeviation(List<Double> scores) {
        double variance = calculateVariance(scores);
        return Math.sqrt(variance);
    }
    
    public double calculateCoefficientOfVariation(List<Double> scores) {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        
        double mean = scores.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        if (mean == 0.0) {
            return 0.0;
        }
        
        double stdDev = calculateStandardDeviation(scores);
        return (stdDev / mean) * 100.0; // Return as percentage
    }
    
    public boolean isVarianceExceeded(List<Double> scores) {
        double cv = calculateCoefficientOfVariation(scores);
        return cv > VARIANCE_THRESHOLD;
    }
}
