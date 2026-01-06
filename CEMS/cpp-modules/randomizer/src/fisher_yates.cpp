#include "fisher_yates.h"
#include <random>
#include <chrono>

void FisherYatesShuffle(std::vector<int>& array) {
    std::mt19937 rng(std::chrono::steady_clock::now().time_since_epoch().count());
    
    for (int i = array.size() - 1; i > 0; i--) {
        std::uniform_int_distribution<int> dist(0, i);
        int j = dist(rng);
        std::swap(array[i], array[j]);
    }
}
