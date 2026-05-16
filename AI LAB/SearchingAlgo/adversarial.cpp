#include <stdio.h>
#include <limits.h>

#define PLAYER_X 1
#define PLAYER_O -1
#define EMPTY 0

int gameBoard[3][3] = {
    {0, 0, 0},
    {0, 0, 0},
    {0, 0, 0}
};

int evaluateBoard() {
    for (int row = 0; row < 3; row++) {
        if (gameBoard[row][0] != EMPTY && gameBoard[row][0] == gameBoard[row][1] && gameBoard[row][1] == gameBoard[row][2]) {
            return (gameBoard[row][0] == PLAYER_X) ? 10 : -10;
        }
    }
    for (int col = 0; col < 3; col++) {
        if (gameBoard[0][col] != EMPTY && gameBoard[0][col] == gameBoard[1][col] && gameBoard[1][col] == gameBoard[2][col]) {
            return (gameBoard[0][col] == PLAYER_X) ? 10 : -10;
        }
    }
    if (gameBoard[0][0] != EMPTY && gameBoard[0][0] == gameBoard[1][1] && gameBoard[1][1] == gameBoard[2][2]) {
        return (gameBoard[0][0] == PLAYER_X) ? 10 : -10;
    }
    if (gameBoard[0][2] != EMPTY && gameBoard[0][2] == gameBoard[1][1] && gameBoard[1][1] == gameBoard[2][0]) {
        return (gameBoard[0][2] == PLAYER_X) ? 10 : -10;
    }
    return 0;
}

int areMovesLeft() {
    for (int row = 0; row < 3; row++) {
        for (int col = 0; col < 3; col++) {
            if (gameBoard[row][col] == EMPTY) return 1;
        }
    }
    return 0;
}

int minimax(int depth, int isMaximizingPlayer, int alpha, int beta) {
    int boardScore = evaluateBoard();

    if (boardScore == 10) return boardScore - depth;
    if (boardScore == -10) return boardScore + depth;
    if (!areMovesLeft()) return 0;

    int bestScore;

    if (isMaximizingPlayer) {
        bestScore = INT_MIN;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (gameBoard[row][col] == EMPTY) {
                    gameBoard[row][col] = PLAYER_X;
                    int score = minimax(depth + 1, 0, alpha, beta);
                    gameBoard[row][col] = EMPTY;
                    bestScore = (score > bestScore) ? score : bestScore;
                    alpha = (alpha > bestScore) ? alpha : bestScore;
                    if (beta <= alpha) return bestScore;
                }
            }
        }
    } else {
        bestScore = INT_MAX;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (gameBoard[row][col] == EMPTY) {
                    gameBoard[row][col] = PLAYER_O;
                    int score = minimax(depth + 1, 1, alpha, beta);
                    gameBoard[row][col] = EMPTY;
                    bestScore = (score < bestScore) ? score : bestScore;
                    beta = (beta < bestScore) ? beta : bestScore;
                    if (beta <= alpha) return bestScore;
                }
            }
        }
    }
    return bestScore;
}

void findOptimalMove() {
    int highestScore = INT_MIN;
    int bestRow = -1, bestCol = -1;

    for (int row = 0; row < 3; row++) {
        for (int col = 0; col < 3; col++) {
            if (gameBoard[row][col] == EMPTY) {
                gameBoard[row][col] = PLAYER_X;
                int moveScore = minimax(0, 0, INT_MIN, INT_MAX);
                gameBoard[row][col] = EMPTY;
                if (moveScore > highestScore) {
                    bestRow = row;
                    bestCol = col;
                    highestScore = moveScore;
                }
            }
        }
    }
    printf("Best move: Row %d, Column %d\n", bestRow, bestCol);
}

int main() {
    gameBoard[0][0] = PLAYER_X;
    gameBoard[1][1] = PLAYER_O;
    gameBoard[2][2] = PLAYER_X;

    findOptimalMove();
    return 0;
}
