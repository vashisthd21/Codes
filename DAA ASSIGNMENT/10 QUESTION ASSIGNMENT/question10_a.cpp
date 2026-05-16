#include <iostream>
#include <climits>
using namespace std;

int matrixChainOrder(int p[], int n) {
    int dp[n][n];  // dp[i][j] will store the minimum multiplication cost from A_i to A_j

    // Initialize the diagonal to zero (base case: multiplying one matrix costs nothing)
    for (int i = 1; i < n; i++) {
        dp[i][i] = 0;
    }

    // L is the chain length
    for (int L = 2; L < n; L++) {  // L = 2 means we are checking chains of length 2
        for (int i = 1; i <= n - L; i++) {
            int j = i + L - 1;
            dp[i][j] = INT_MAX;

            // Check all possible split points to minimize cost
            for (int k = i; k <= j - 1; k++) {
                int cost = dp[i][k] + dp[k + 1][j] + p[i - 1] * p[k] * p[j];
                if (cost < dp[i][j]) {
                    dp[i][j] = cost;
                }
            }
        }
    }

    // The minimum cost to multiply matrices A1 to An-1
    return dp[1][n - 1];
}

int main() {
    int arr[] = {1, 2, 3, 4};  // Example dimensions for matrices A1 (1x2), A2 (2x3), A3 (3x4)
    int n = sizeof(arr) / sizeof(arr[0]);

    cout << "Minimum number of multiplications is " << matrixChainOrder(arr, n) << endl;
return 0;
}
