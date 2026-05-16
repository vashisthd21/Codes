#include <iostream>
#include <vector>
#include <climits>  // For INT_MAX
using namespace std;

// Function to implement Floyd-Warshall Algorithm
void floydWarshall(vector<vector<int>>& graph, int V) {
    // dist will store the shortest distances between every pair of vertices
    vector<vector<int>> dist(V, vector<int>(V, INT_MAX));

    // Initialize the distance matrix with input graph values
    for (int i = 0; i < V; ++i) {
        for (int j = 0; j < V; ++j) {
            if (i == j) {
                dist[i][j] = 0;  // Distance to itself is 0
            } else if (graph[i][j] != 0) {
                dist[i][j] = graph[i][j];  // Direct edge weight
            }
        }
    }

    // Applying Floyd-Warshall algorithm
    for (int k = 0; k < V; ++k) {
        for (int i = 0; i < V; ++i) {
            for (int j = 0; j < V; ++j) {
                // Check if a shorter path exists via vertex k
                if (dist[i][k] != INT_MAX && dist[k][j] != INT_MAX && dist[i][j] > dist[i][k] + dist[k][j]) {
                    dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }
    }

    // Output the shortest distance matrix
    cout << "Shortest distance matrix:" << endl;
    for (int i = 0; i < V; ++i) {
        for (int j = 0; j < V; ++j) {
            if (dist[i][j] == INT_MAX) {
                cout << "INF ";  // No path exists
            } else {
                cout << dist[i][j] << " ";
            }
        }
        cout << endl;
    }
}

int main() {
    // Example graph represented as an adjacency matrix
    // graph[i][j] is the weight of the edge from vertex i to vertex j
    // 0 represents no direct edge between vertices

    int V = 6;  // Number of vertices
    vector<vector<int>> graph = {
        {0, 3, 0, 0, 0, 0},
        {3, 0, 1, 0, 0, 0},
        {0, 1, 0, 7, 0, 2},
        {0, 0, 7, 0, 2, 3},
        {0, 0, 0, 2, 0, 1},
        {0, 0, 2, 3, 1, 0}
    };

    floydWarshall(graph, V);

    return 0;
}
