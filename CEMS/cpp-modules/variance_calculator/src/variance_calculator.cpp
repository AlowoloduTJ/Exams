#include "variance_calculator.h"
#include <cmath>
#include <algorithm>

double CalculateVariance(const std::vector<double>& scores) {
    if (scores.empty()) {
        return 0.0;
    }
    
    if (scores.size() == 1) {
        return 0.0;
    }
    
    // Calculate mean
    double sum = 0.0;
    for (double score : scores) {
        sum += score;
    }
    double mean = sum / scores.size();
    
    // Calculate variance
    double variance = 0.0;
    for (double score : scores) {
        variance += (score - mean) * (score - mean);
    }
    variance /= scores.size();
    
    return variance;
}

double CalculateStandardDeviation(const std::vector<double>& scores) {
    double variance = CalculateVariance(scores);
    return std::sqrt(variance);
}

double CalculateCoefficientOfVariation(const std::vector<double>& scores) {
    if (scores.empty()) {
        return 0.0;
    }
    
    double mean = 0.0;
    for (double score : scores) {
        mean += score;
    }
    mean /= scores.size();
    
    if (mean == 0.0) {
        return 0.0;
    }
    
    double stdDev = CalculateStandardDeviation(scores);
    return (stdDev / mean) * 100.0; // Return as percentage
}

bool IsVarianceExceeded(const std::vector<double>& scores, double threshold) {
    double cv = CalculateCoefficientOfVariation(scores);
    return cv > threshold;
}
