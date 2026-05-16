#include <iostream>
#include <climits>
#include <vector>
using namespace std;

int matrixChainOrder(int p[], int n) {
    int dp[n][n];  // dp[i][j] stores the minimum multiplication cost from A_i to A_j

    for (int i = 1; i < n; i++) {
        dp[i][i] = 0;
    }

    for (int L = 2; L < n; L++) {  
        for (int i = 1; i <= n - L; i++) {
            int j = i + L - 1;
            dp[i][j] = INT_MAX;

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
    // Test Case 1: Example matrices with dimensions [1x2], [2x3], [3x4]
    int arr1[] = {1, 2, 3, 4};  
    int n1 = sizeof(arr1) / sizeof(arr1[0]);
    cout << "Test Case 1: Minimum number of multiplications is " << matrixChainOrder(arr1, n1) << endl;

    // Test Case 2: Example matrices with dimensions [10x20], [20x30], [30x40], [40x30]
    int arr2[] = {10, 20, 30, 40, 30};  
    int n2 = sizeof(arr2) / sizeof(arr2[0]);
    cout << "Test Case 2: Minimum number of multiplications is " << matrixChainOrder(arr2, n2) << endl;

    // Test Case 3: Example matrices with dimensions [1x10], [10x1], [1x1], [1x10]
    int arr3[] = {1, 10, 1, 1, 10};
    int n3 = sizeof(arr3) / sizeof(arr3[0]);
    cout << "Test Case 3: Minimum number of multiplications is " << matrixChainOrder(arr3, n3) << endl;

    // Test Case 4: A larger number of matrices [5x10], [10x5], [5x10], [10x5], [5x10]
    int arr4[] = {5, 10, 5, 10, 5, 10};  
    int n4 = sizeof(arr4) / sizeof(arr4[0]);
    cout << "Test Case 4: Minimum number of multiplications is " << matrixChainOrder(arr4, n4) << endl;

    return 0;
}
