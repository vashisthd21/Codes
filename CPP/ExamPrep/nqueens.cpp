#include <iostream>
#include <vector>
using namespace std;

vector<int> x;

bool place(int k, int col) {
    for (int prev = 1; prev < k; prev++) {
        if (x[prev] == col || abs(x[prev] - col) == abs(prev - k)) {
            return false; // Same column or diagonal
        }
    }
    return true;
}

void nQueens(int k, int n) {
    for (int col = 0; col < n; col++) {
        if (place(k, col)) {
            x[k] = col;
            if (k == n) { // Solution found
                for (int i = 1; i <= n; i++) cout << x[i] << " ";
                cout << "\n";
            } else {
                nQueens(k + 1, n);
            }
        }
    }
}

int main() {
    int n = 8;
    x.resize(n + 1, 0);
    nQueens(1, n);
    return 0;
}