#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;
int minimax(const vector<vector<int>>& game_tree, int depth, bool isMax) {
    if (depth == 2) {
        if (isMax) {
            return max(game_tree[0][0], game_tree[0][1]);
        } else {
            return max(game_tree[1][0], game_tree[1][1]);
        }
    }

    if (isMax) {
        return max(minimax(game_tree, depth + 1, false), minimax(game_tree, depth + 1, false));
    }
    else {
        return min(minimax(game_tree, depth + 1, true), minimax(game_tree, depth + 1, true));
    }
}

int main() {
    vector<vector<int>> game_tree = {{3, 5}, {2, 9}};

    int best_score = minimax(game_tree, 0, true);

    cout << "Best score for maximizing player: " << best_score << endl;

    return 0;
}
