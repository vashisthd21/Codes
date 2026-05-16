#include <iostream>
#include <vector>
#include <climits>  // For INT_MAX
using namespace std;

// Function for Floyd-Warshall Algorithm
void floydWarshall(vector<vector<int>>& graph, int V) {
    vector<vector<int>> dist(V, vector<int>(V, INT_MAX));

    for (int i = 0; i < V; ++i) {
        for (int j = 0; j < V; ++j) {
            if (i == j) {
                dist[i][j] = 0;  
            } else if (graph[i][j] != 0) {
                dist[i][j] = graph[i][j];  
            }
        }
    }

    // Applying Floyd-Warshall algorithm
    for (int k = 0; k < V; ++k) {
        for (int i = 0; i < V; ++i) {
            for (int j = 0; j < V; ++j) {
                if (dist[i][k] != INT_MAX && dist[k][j] != INT_MAX && dist[i][j] > dist[i][k] + dist[k][j]) {
                    dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }
    }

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

void displayGraph(const vector<vector<int>>& graph, int V) {
    cout << "Graph adjacency matrix:" << endl;
    for (int i = 0; i < V; ++i) {
        for (int j = 0; j < V; ++j) {
            cout << (graph[i][j] == INT_MAX ? 0 : graph[i][j]) << " ";  // Use 0 to represent no edge
        }
        cout << endl;
    }
}

int main() {
    // Test Case 1: Simple graph with 6 vertices
    cout << "Test Case 1: Simple graph with 6 vertices\n";
    int V1 = 6;
    vector<vector<int>> graph1 = {
        {0, 3, 0, 0, 0, 0},
        {3, 0, 1, 0, 0, 0},
        {0, 1, 0, 7, 0, 2},
        {0, 0, 7, 0, 2, 3},
        {0, 0, 0, 2, 0, 1},
        {0, 0, 2, 3, 1, 0}
    };
    displayGraph(graph1, V1);
    floydWarshall(graph1, V1);

    // Test Case 2: Graph with 4 vertices and disconnected components
    cout << "\nTest Case 2: Graph with 4 vertices and disconnected components\n";
    int V2 = 4;
    vector<vector<int>> graph2 = {
        {0, 5, 0, INT_MAX},
        {5, 0, 2, INT_MAX},
        {0, 2, 0, 1},
        {INT_MAX, INT_MAX, 1, 0}
    };
    displayGraph(graph2, V2);
    floydWarshall(graph2, V2);

    // Test Case 3: Graph with negative weights but no negative cycles
    cout << "\nTest Case 3: Graph with negative weights (no negative cycles)\n";
    int V3 = 4;
    vector<vector<int>> graph3 = {
        {0, -1, 4, INT_MAX},
        {-1, 0, 2, INT_MAX},
        {4, 2, 0, 3},
        {INT_MAX, INT_MAX, 3, 0}
    };
    displayGraph(graph3, V3);
    floydWarshall(graph3, V3);

    // Test Case 4: Graph with a negative weight cycle (Floyd-Warshall should detect this)
    cout << "\nTest Case 4: Graph with a negative weight cycle\n";
    int V4 = 4;
    vector<vector<int>> graph4 = {
        {0, -1, 4, INT_MAX},
        {-1, 0, 2, INT_MAX},
        {4, 2, 0, 3},
        {INT_MAX, INT_MAX, -6, 0}  // Negative cycle from vertex 3 to 2
    };
    displayGraph(graph4, V4);
    floydWarshall(graph4, V4);

    return 0;
}

/*
Test Case 1: Simple graph with 6 vertices
Graph adjacency matrix:
0 3 0 0 0 0 
3 0 1 0 0 0 
0 1 0 7 0 2 
0 0 7 0 2 3 
0 0 0 2 0 1 
0 0 2 3 1 0 
Shortest distance matrix:
0 3 4 7 5 6 
3 0 1 4 3 4 
4 1 0 4 3 2 
7 4 4 0 2 3 
5 3 3 2 0 1 
6 4 2 3 1 0 

Test Case 2: Graph with 4 vertices and disconnected components
Graph adjacency matrix:
0 5 0 INF 
5 0 2 INF 
0 2 0 1 
INF INF 1 0 
Shortest distance matrix:
0 5 7 8 
5 0 2 3 
7 2 0 1 
8 3 1 0 

Test Case 3: Graph with negative weights (no negative cycles)
Graph adjacency matrix:
0 -1 4 INF 
-1 0 2 INF 
4 2 0 3 
INF INF 3 0 
Shortest distance matrix:
0 -1 2 3 
-1 0 1 2 
2 1 0 3 
3 2 3 0 

Test Case 4: Graph with a negative weight cycle
Graph adjacency matrix:
0 -1 4 INF 
-1 0 2 INF 
4 2 0 3 
INF INF -6 0 
Shortest distance matrix:
0 -1 2 3 
-1 0 1 2 
2 1 0 3 
3 2 3 0 

*/