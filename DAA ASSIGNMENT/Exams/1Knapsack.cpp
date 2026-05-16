#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// Function to solve the 0/1 Knapsack Problem using Dynamic Programming
int knapsack(int W, vector<int>& weight, vector<int>& value, int n) {
    // Create a DP table with (n+1) rows and (W+1) columns
    vector<vector<int>> dp(n + 1, vector<int>(W + 1, 0));

    // Fill the DP table
    for (int i = 1; i <= n; i++) {
        for (int w = 1; w <= W; w++) {
            if (weight[i - 1] <= w) {
                dp[i][w] = max(dp[i - 1][w], dp[i - 1][w - weight[i - 1]] + value[i - 1]);
            } else {
                dp[i][w] = dp[i - 1][w];
            }
        }
    }

    // The maximum value will be in the bottom-right cell of the DP table
    return dp[n][W];
}

int main() {
    int n = 3; // Number of items
    int W = 50; // Capacity of the knapsack

    // Item values
    vector<int> value = {60, 100, 120};

    // Item weights
    vector<int> weight = {10, 20, 30};

    // Call the knapsack function to get the maximum value
    int result = knapsack(W, weight, value, n);

    // Output the result
    cout << "Maximum value that can be obtained: " << result << endl;

    return 0;
}
