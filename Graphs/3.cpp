#include <iostream>
#include <vector>
#include <queue>
#include <cmath>

using namespace std;

// Function to check if a point (x, y) is inside any circle
bool isInsideAnyCircle(double x, double y, const vector<tuple<int, int, int>>& circles) {
    for (auto& circle : circles) {
        int cx, cy, r;
        tie(cx, cy, r) = circle;
        // Check if the point (x, y) lies inside the circle
        if ((x - cx) * (x - cx) + (y - cy) * (y - cy) <= r * r) {
            return true; // Point is inside or on the circle
        }
    }
    return false; // Point is not inside any circle
}

bool canReachDestination(int X, int Y, int N, vector<tuple<int, int, int>>& circles) {
    // BFS Setup
    queue<pair<int, int>> q;
    vector<vector<bool>> visited(X + 1, vector<bool>(Y + 1, false));  // to track visited positions
    q.push({0, Y});  // Start from the top-left corner (0, Y)
    visited[0][Y] = true;
    
    // Directions for 4 possible moves (left, right, up, down)
    int directions[4][2] = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
    
    while (!q.empty()) {
        auto [x, y] = q.front();
        q.pop();
        
        // If we've reached the bottom-right corner, return true
        if (x == X && y == 0) {
            return true;
        }
        
        // Try all 4 possible directions
        for (auto& dir : directions) {
            int newX = x + dir[0];
            int newY = y + dir[1];
            
            // Check if the new position is within bounds and not visited yet
            if (newX >= 0 && newX <= X && newY >= 0 && newY <= Y && !visited[newX][newY]) {
                // Check if the new position is not inside any circle
                if (!isInsideAnyCircle(newX, newY, circles)) {
                    visited[newX][newY] = true;
                    q.push({newX, newY});
                }
            }
        }
    }
    
    return false;  // If BFS completes without reaching (X, 0), return false
}

int main() {
    int T;
    cin >> T;  // Number of test cases
    
    while (T--) {
        int X, Y;
        cin >> X >> Y;  // Coordinates of the top-right corner of the rectangle
        
        int N;
        cin >> N;  // Number of circles
        
        vector<tuple<int, int, int>> circles(N);
        for (int i = 0; i < N; ++i) {
            int cx, cy, r;
            cin >> cx >> cy >> r;  // Center (cx, cy) and radius r of the circle
            circles[i] = make_tuple(cx, cy, r);
        }
        
        // Check if we can reach the destination
        if (canReachDestination(X, Y, N, circles)) {
            cout << "YES" << endl;
        } else {
            cout << "NO" << endl;
        }
    }
    
    return 0;
}
