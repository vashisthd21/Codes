#include <iostream>
#include <vector>
using namespace std;

// Function to check if placing a queen at (row, col) is safe
bool isSafe(int row, int col, vector<int>& board) {
    // Check the column
    for (int i = 0; i < row; i++) {
        if (board[i] == col || abs(board[i] - col) == abs(i - row)) {
            return false;
        }
    }
    return true;
}

// Recursive function to solve the N Queens problem
void solveNQueens(int row, int n, vector<int>& board, vector<vector<int>>& solutions) {
    if (row == n) {
        // All queens are placed, record the solution
        solutions.push_back(board);
        return;
    }
    
    for (int col = 0; col < n; col++) {
        if (isSafe(row, col, board)) {
            board[row] = col;  // Place the queen at (row, col)
            solveNQueens(row + 1, n, board, solutions);  // Recur for the next row
            // No need to backtrack, just try the next column
        }
    }
}

// Function to print the board
void printBoard(const vector<int>& board) {
    int n = board.size();
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if (board[i] == j) {
                cout << "Q ";
            } else {
                cout << ". ";
            }
        }
        cout << endl;
    }
    cout << endl;
}

// Main function to solve the N Queens problem and print all solutions
int main() {
    int N;
    cout << "Enter the value of N: ";
    cin >> N;

    vector<int> board(N, -1);  // Board initialization with -1 (no queen placed)
    vector<vector<int>> solutions;  // To store all the solutions

    solveNQueens(0, N, board, solutions);

    cout << "Total solutions: " << solutions.size() << endl;
    for (const auto& solution : solutions) {
        printBoard(solution);
    }

    return 0;
}
