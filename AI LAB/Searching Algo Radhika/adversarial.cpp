#include <stdio.h>
#include <limits.h>

#define HUMAN 1
#define COMPUTER -1
#define BLANK 0

int grid[3][3] = {
    {0, 0, 0},
    {0, 0, 0},
    {0, 0, 0}
};

// Function to check game outcome
int check_winner() {
    for (int line = 0; line < 3; line++) {
        if (grid[line][0] != BLANK && grid[line][0] == grid[line][1] && grid[line][1] == grid[line][2]) {
            return (grid[line][0] == HUMAN) ? 10 : -10;
        }
    }
    for (int column = 0; column < 3; column++) {
        if (grid[0][column] != BLANK && grid[0][column] == grid[1][column] && grid[1][column] == grid[2][column]) {
            return (grid[0][column] == HUMAN) ? 10 : -10;
        }
    }
    if (grid[0][0] != BLANK && grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2]) {
        return (grid[0][0] == HUMAN) ? 10 : -10;
    }
    if (grid[0][2] != BLANK && grid[0][2] == grid[1][1] && grid[1][1] == grid[2][0]) {
        return (grid[0][2] == HUMAN) ? 10 : -10;
    }
    return 0;
}

// Check for available moves
int has_empty_cells() {
    for (int row = 0; row < 3; row++)
        for (int col = 0; col < 3; col++)
            if (grid[row][col] == BLANK) return 1;
    return 0;
}

// Minimax with Alpha-Beta optimization
int calculate_move(int level, int is_human_turn, int min_val, int max_val) {
    int result = check_winner();

    if (result == 10) return result - level;
    if (result == -10) return result + level;
    if (!has_empty_cells()) return 0;

    int optimal_score;
    
    if (is_human_turn) {
        optimal_score = INT_MIN;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (grid[row][col] == BLANK) {
                    grid[row][col] = HUMAN;
                    int current_val = calculate_move(level + 1, 0, min_val, max_val);
                    grid[row][col] = BLANK;
                    if (current_val > optimal_score) optimal_score = current_val;
                    if (optimal_score > min_val) min_val = optimal_score;
                    if (max_val <= min_val) return optimal_score;
                }
            }
        }
    } else {
        optimal_score = INT_MAX;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (grid[row][col] == BLANK) {
                    grid[row][col] = COMPUTER;
                    int current_val = calculate_move(level + 1, 1, min_val, max_val);
                    grid[row][col] = BLANK;
                    if (current_val < optimal_score) optimal_score = current_val;
                    if (optimal_score < max_val) max_val = optimal_score;
                    if (max_val <= min_val) return optimal_score;
                }
            }
        }
    }
    return optimal_score;
}

// Determine optimal move
void get_optimal_move() {
    int highest_score = INT_MIN;
    int optimal_row = -1, optimal_col = -1;

    for (int row = 0; row < 3; row++) {
        for (int col = 0; col < 3; col++) {
            if (grid[row][col] == BLANK) {
                grid[row][col] = HUMAN;
                int score = calculate_move(0, 0, INT_MIN, INT_MAX);
                grid[row][col] = BLANK;
                if (score > highest_score) {
                    optimal_row = row;
                    optimal_col = col;
                    highest_score = score;
                }
            }
        }
    }
    printf("Optimal move: Row %d, Column %d\n", optimal_row, optimal_col);
}

// Main function
int main() {
    grid[0][0] = HUMAN;
    grid[1][1] = COMPUTER;
    grid[2][2] = HUMAN;

    get_optimal_move();
    return 0;
}