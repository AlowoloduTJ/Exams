#include "question_randomizer.h"
#include "fisher_yates.h"
#include <algorithm>
#include <random>

std::vector<int> RandomizeQuestions(int totalQuestions, int numToSelect) {
    if (numToSelect > totalQuestions) {
        numToSelect = totalQuestions;
    }
    
    // Create vector of question indices
    std::vector<int> indices(totalQuestions);
    for (int i = 0; i < totalQuestions; i++) {
        indices[i] = i;
    }
    
    // Shuffle using Fisher-Yates
    FisherYatesShuffle(indices);
    
    // Return first numToSelect indices
    std::vector<int> result(indices.begin(), indices.begin() + numToSelect);
    return result;
}
