#include <bits/stdc++.h>
using namespace std;

int knapsack(int W, vector<int>& weights, vector<int>& values, int n) {

    vector<vector<int>> dp(n + 1, vector<int>(W + 1, 0));

    for (int i = 1; i <= n; i++) {
        for (int w = 1; w <= W; w++) {
            if (weights[i - 1] <= w) {
                dp[i][w] = max(dp[i - 1][w], values[i - 1] + dp[i - 1][w - weights[i - 1]]);
            } else {
                dp[i][w] = dp[i - 1][w];
            }
        }
    }

    return dp[n][W];
}

int main() {
    int W = 50;  // Knapsack capacity
    vector<int> weights = {10, 20, 30};  // Weights of items
    vector<int> values = {60, 100, 120};  // Values of items
    int n = weights.size();  // Number of items

    // Call the knapsack function to get the maximum value
    int max_value = knapsack(W, weights, values, n);
    cout << "Maximum value in Knapsack: " << max_value << endl;

    return 0;
}
