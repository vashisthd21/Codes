#include <iostream>
#include <vector>
using namespace std;

#define V 5  // Number of vertices in the graph

// Utility function to print the Hamiltonian cycle
void printSolution(const vector<int>& path) {
    cout << "Hamiltonian Cycle: ";
    for (int i = 0; i < V; i++) {
        cout << path[i] << " ";
    }
    cout << path[0] << endl; // To complete the cycle
}

// Function to check if the current vertex can be added to the Hamiltonian cycle
bool isSafe(int v, const vector<vector<int>>& graph, const vector<int>& path, int pos) {
    // Check if this vertex is an adjacent vertex of the previously added vertex.
    if (graph[path[pos - 1]][v] == 0) {
        return false;
    }

    // Check if the vertex has already been included in the path
    for (int i = 0; i < pos; i++) {
        if (path[i] == v) {
            return false;
        }
    }

    return true;
}

// Recursive utility function to find the Hamiltonian cycle
bool hamCycleUtil(const vector<vector<int>>& graph, vector<int>& path, int pos) {
    // Base case: If all vertices are included in the cycle
    if (pos == V) {
        // Check if the last vertex is connected to the first vertex
        if (graph[path[pos - 1]][path[0]] == 1) {
            return true;
        }
        return false;
    }

    // Try different vertices as the next candidate in the Hamiltonian cycle
    for (int v = 1; v < V; v++) {
        if (isSafe(v, graph, path, pos)) {
            path[pos] = v;

            // Recur to construct the rest of the cycle
            if (hamCycleUtil(graph, path, pos + 1)) {
                return true;
            }

            // Backtrack: Remove the vertex if adding it does not lead to a solution
            path[pos] = -1;
        }
    }

    return false;
}

// Function to find the Hamiltonian cycle
bool hamCycle(const vector<vector<int>>& graph) {
    vector<int> path(V, -1);

    // Start the cycle with the first vertex
    path[0] = 0;

    // Start the recursive search
    if (!hamCycleUtil(graph, path, 1)) {
        cout << "No Hamiltonian Cycle exists" << endl;
        return false;
    }

    printSolution(path);
    return true;
}

int main() {
    // Example graph (Adjacency matrix representation)
    vector<vector<int>> graph = {
        {0, 1, 0, 1, 0},
        {1, 0, 1, 1, 0},
        {0, 1, 0, 1, 1},
        {1, 1, 1, 0, 1},
        {0, 0, 1, 1, 0}
    };

    // Find Hamiltonian cycle
    hamCycle(graph);

    return 0;
}

/*
Pseudo Code :
1. Define a recursive function `findHamiltonianCycle(graph, path, pos)`
    a. If `pos` equals the number of vertices:
        i. If the last vertex in the path is connected to the first vertex, print the cycle.
    b. For each vertex:
        i. Check if it is safe to add the vertex to the path.
        ii. If safe, add the vertex to the path and recurse to the next position.
        iii. If the recursive call returns false, remove the vertex (backtrack) and try the next vertex.

2. If all recursive calls fail, there is no Hamiltonian cycle.
*/