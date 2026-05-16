#include <iostream>
#include <vector>
using namespace std;

// Function to check if it's safe to color vertex v with color c
bool isSafe(int v, const vector<vector<int>>& graph, vector<int>& colors, int c) {
    for (int i = 0; i < graph.size(); i++) {
        if (graph[v][i] == 1 && colors[i] == c) {
            return false;  // Adjacent vertex has the same color
        }
    }
    return true;
}

// Utility function to solve the M-coloring problem using backtracking
bool mColoringUtil(const vector<vector<int>>& graph, vector<int>& colors, int m, int v) {
    if (v == graph.size()) {
        return true;  // All vertices are colored
    }

    for (int c = 1; c <= m; c++) {
        if (isSafe(v, graph, colors, c)) {
            colors[v] = c;  // Assign color c to vertex v
            if (mColoringUtil(graph, colors, m, v + 1)) {
                return true;  // Recur for the next vertex
            }
            colors[v] = 0;  // Backtrack if assigning color c doesn't lead to a solution
        }
    }
    return false;  // If no color can be assigned to vertex v
}

// Function to solve the M-coloring problem
bool mColoring(const vector<vector<int>>& graph, int m) {
    vector<int> colors(graph.size(), 0);  // Initialize all vertices as uncolored (0)

    // Call the recursive utility function to solve the problem
    if (mColoringUtil(graph, colors, m, 0)) {
        // Print the solution
        cout << "Solution found: \n";
        for (int i = 0; i < graph.size(); i++) {
            cout << "Vertex " << i << " is colored with color " << colors[i] << endl;
        }
        return true;
    }

    cout << "Solution does not exist.\n";
    return false;
}

int main() {
    // Example graph (Adjacency matrix representation)
    vector<vector<int>> graph = {
        {0, 1, 1, 1},
        {1, 0, 1, 0},
        {1, 1, 0, 1},
        {1, 0, 1, 0}
    };

    int m = 3;  // Number of colors
    mColoring(graph, m);  // Try to color the graph with 3 colors

    return 0;
}

/*
1. Define a function `isSafe(v, color, graph, colors)`:
   a. For each adjacent vertex `u` of vertex `v`, check if `color[v]` is equal to `color[u]`.
   b. If it is, return false (the coloring is not valid).
   c. If it is not, return true.

2. Define a recursive function `mColoringUtil(graph, colors, m, v)`:
   a. If all vertices are assigned a color (i.e., `v == number of vertices`), return true.
   b. For each color from 1 to `m`, try to assign the color to vertex `v`.
      i. If it is safe to assign the color to vertex `v`, assign the color and recursively call the function for the next vertex.
      ii. If the recursive call returns true, we have a valid solution.
      iii. If the recursive call returns false, backtrack (remove the color and try the next color).
   c. If no color can be assigned, return false.

3. Define the main function `mColoring(graph, m)`:
   a. Initialize a `colors` array with -1 (indicating no colors are assigned).
   b. Call the recursive function `mColoringUtil`.
   c. If it returns true, print the solution (the color assignments).
   d. If it returns false, print "No solution".
*/