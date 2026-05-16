#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// Function to compute the length of the Longest Common Subsequence
int longestCommonSubsequence(string X, string Y) {
    int m = X.length();
    int n = Y.length();

    // Create a 2D DP table with dimensions (m+1) x (n+1)
    vector<vector<int>> dp(m + 1, vector<int>(n + 1, 0));

    // Fill the DP table
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            // If characters match, increment the LCS length
            if (X[i - 1] == Y[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                // Otherwise, take the maximum from excluding one character either from X or Y
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    // The length of the LCS is in the bottom-right cell of the DP table
    return dp[m][n];
}

// Function to print the LCS (optional, if needed to show the subsequence itself)
void printLCS(string X, string Y) {
    int m = X.length();
    int n = Y.length();

    // Create the DP table
    vector<vector<int>> dp(m + 1, vector<int>(n + 1, 0));

    // Fill the DP table
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (X[i - 1] == Y[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    // Backtrack to find the LCS string
    int i = m, j = n;
    string lcs = "";
    while (i > 0 && j > 0) {
        if (X[i - 1] == Y[j - 1]) {
            lcs = X[i - 1] + lcs;
            i--;
            j--;
        } else if (dp[i - 1][j] > dp[i][j - 1]) {
            i--;
        } else {
            j--;
        }
    }

    cout << "LCS: " << lcs << endl;
}

int main() {
    string X = "ABCBDAB";
    string Y = "BDCABA";

    // Find the length of the Longest Common Subsequence
    cout << "Length of LCS: " << longestCommonSubsequence(X, Y) << endl;

    // Optionally, print the LCS itself
    printLCS(X, Y);

    return 0;
}

/*
pseudo Code:
1. Create a 2D DP table of size (m+1) x (n+1) where m and n are the lengths of X and Y, respectively.
2. Initialize dp[0][j] = 0 and dp[i][0] = 0 for all i, j.
3. For each i from 1 to m:
    For each j from 1 to n:
        if X[i-1] == Y[j-1]:
            dp[i][j] = dp[i-1][j-1] + 1
        else:
            dp[i][j] = max(dp[i-1][j], dp[i][j-1])
4. Return dp[m][n] (this will be the length of the LCS).
*/