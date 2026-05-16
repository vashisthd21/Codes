#include <iostream>
#include <vector>
#include <climits>

using namespace std;

// Function to find the minimum number of scalar multiplications needed
int matrixChainMultiplication(vector<int>& p) {
    int n = p.size() - 1;  // Number of matrices (size of p - 1)
    
    // DP table to store the minimum number of scalar multiplications
    vector<vector<int>> dp(n, vector<int>(n, 0));

    // l is the chain length.
    for (int l = 2; l <= n; l++) {  // l is the length of the chain
        for (int i = 0; i < n - l + 1; i++) {
            int j = i + l - 1;  // j is the end index of the chain
            dp[i][j] = INT_MAX;  // Set initial value as infinity
            
            // Try all possible points to split the chain
            for (int k = i; k < j; k++) {
                // Cost of multiplying two sub-chains and the cost of multiplying their results
                int q = dp[i][k] + dp[k + 1][j] + p[i] * p[k + 1] * p[j + 1];
                dp[i][j] = min(dp[i][j], q);
            }
        }
    }
    
    // The result is the minimum number of multiplications needed to multiply matrices A1 to An
    return dp[0][n - 1];
}

int main() {
    // Array of dimensions. The size of the matrix chain is one less than the number of dimensions
    vector<int> p = {10, 20, 30, 40, 30};
    
    // Find and print the minimum number of scalar multiplications
    cout << "Minimum number of scalar multiplications: " << matrixChainMultiplication(p) << endl;
    
    return 0;
}

/*
1. Let p be the array containing the dimensions of the matrices, with p[i-1] x p[i] for matrix Ai.
2. Create a 2D DP table dp of size n x n.
3. Initialize dp[i][i] = 0 for all i.
4. For chain length l = 2 to n:
    For i = 1 to n - l + 1:
        Let j = i + l - 1.
        dp[i][j] = infinity.
        For k = i to j - 1:
            dp[i][j] = min(dp[i][j], dp[i][k] + dp[k+1][j] + p[i-1] * p[k] * p[j]).
5. The minimum number of scalar multiplications is dp[1][n].
*/