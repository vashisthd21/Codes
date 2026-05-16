#include <iostream>
#include <limits>
using namespace std;

const int SIZE = 3;
char board[SIZE][SIZE] = { {' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '} };

void printBoard() {
    cout << "-------------\n";
    for (int i = 0; i < SIZE; i++) {
        cout << "| ";
        for (int j = 0; j < SIZE; j++) {
            cout << board[i][j] << " | ";
        }
        cout << "\n-------------\n";
    }
}

bool hasMovesRemaining() {
    for (int i = 0; i < SIZE; i++)
        for (int j = 0; j < SIZE; j++)
            if (board[i][j] == ' ')
                return true;
    return false;
}

int evaluateBoard() {
    for (int i = 0; i < SIZE; i++) {
        if (board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
            if (board[i][0] == 'O') return 10;
            if (board[i][0] == 'X') return -10;
        }
        if (board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
            if (board[0][i] == 'O') return 10;
            if (board[0][i] == 'X') return -10;
        }
    }
    if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        if (board[0][0] == 'O') return 10;
        if (board[0][0] == 'X') return -10;
    }
    if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        if (board[0][2] == 'O') return 10;
        if (board[0][2] == 'X') return -10;
    }
    return 0;
}

int minimax(bool isMaximizing) {
    int score = evaluateBoard();
    if (score == 10 || score == -10) return score;
    if (!hasMovesRemaining()) return 0;

    if (isMaximizing) {
        int best = -1000;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = 'O';
                    best = max(best, minimax(false));
                    board[i][j] = ' ';
                }
            }
        }
        return best;
    } else {
        int best = 1000;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = 'X';
                    best = min(best, minimax(true));
                    board[i][j] = ' ';
                }
            }
        }
        return best;
    }
}

pair<int, int> determineBestMove() {
    int bestValue = -1000;
    pair<int, int> bestMove = {-1, -1};
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE; j++) {
            if (board[i][j] == ' ') {
                board[i][j] = 'O';
                int moveValue = minimax(false);
                board[i][j] = ' ';
                if (moveValue > bestValue) {
                    bestMove = {i, j};
                    bestValue = moveValue;
                }
            }
        }
    }
    return bestMove;
}

bool isGameFinished() {
    int score = evaluateBoard();
    return (score == 10 || score == -10 || !hasMovesRemaining());
}

int main() {
    cout << "Welcome to Tic-Tac-Toe with Minimax AI\n";
    printBoard();

    while (true) {
        int row, col;
        cout << "Enter your move (row and column, 0-2): ";
        cin >> row >> col;

        if (board[row][col] != ' ') {
            cout << "Invalid move. Please try again.\n";
            continue;
        }

        board[row][col] = 'X';
        printBoard();

        if (isGameFinished()) {
            int score = evaluateBoard();
            if (score == -10) cout << "Player wins!\n";
            else cout << "The game ends in a draw.\n";
            break;
        }

        cout << "AI is calculating its move...\n";
        pair<int, int> aiMove = determineBestMove();
        board[aiMove.first][aiMove.second] = 'O';
        cout << "AI selects: " << aiMove.first << ", " << aiMove.second << "\n";
        printBoard();

        if (isGameFinished()) {
            int score = evaluateBoard();
            if (score == 10) cout << "AI wins!\n";
            else cout << "The game ends in a draw.\n";
            break;
        }
    }
    return 0;
}