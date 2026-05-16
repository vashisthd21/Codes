#include <iostream>
#include <algorithm>
using namespace std;

// Function to calculate the sum of distinct MST weights
long long compute_possible_weights(int N, int M) {
    // The number of edges in the complete graph
    long long total_edges = (long long)N * (N - 1) / 2;
    
    // The number of 0-weight edges
    long long zero_weight_edges = total_edges - M;
    
    // Minimum and maximum possible weights for the MST
    // Minimum weight: The MST needs N-1 edges, so if there are enough 0-weight edges, it can have weight 0.
    long long min_weight = max(0LL, N - 1 - zero_weight_edges);  // The minimum weight is max(0, number of 1's used)
    long long max_weight = min(M, N - 1);  // The maximum weight is the number of 1's edges in MST (can use at most N-1 edges)
    
    // If min_weight > max_weight, it means no valid MST weight is possible
    if (min_weight > max_weight) {
        return 0;
    }
    
    // The sum of the distinct MST weights is the sum of all integers from min_weight to max_weight.
    long long result = 0;
    for (long long weight = min_weight; weight <= max_weight; weight++) {
        result += weight;
    }
    
    return result;
}

int main() {
    int T;
    cin >> T;  // Number of test cases
    
    while (T--) {
        int N, M;
        cin >> N >> M;
        
        // Compute and print the result for the current test case
        cout << compute_possible_weights(N, M) << endl;
    }
    
    return 0;
}
