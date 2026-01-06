#ifndef VARIANCE_CALCULATOR_H
#define VARIANCE_CALCULATOR_H

#include <vector>

double CalculateVariance(const std::vector<double>& scores);
double CalculateStandardDeviation(const std::vector<double>& scores);
double CalculateCoefficientOfVariation(const std::vector<double>& scores);
bool IsVarianceExceeded(const std::vector<double>& scores, double threshold);

#endif // VARIANCE_CALCULATOR_H
