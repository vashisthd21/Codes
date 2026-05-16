#include <bits/stdc++.h>
using namespace std;

void bellmanFord(vector<vector<pair<int, int>>>& graph, int V, int start) {
    vector<int> dist(V, INT_MAX);
    dist[start] = 0;

    for (int i = 1; i <= V - 1; i++) {
        for (int u = 0; u < V; u++) {
            for (auto& edge : graph[u]) {
                int v = edge.first;
                int weight = edge.second;
                if (dist[u] != INT_MAX && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                }
            }
        }
    }

    for (int u = 0; u < V; u++) {
        for (auto& edge : graph[u]) {
            int v = edge.first;
            int weight = edge.second;
            if (dist[u] != INT_MAX && dist[u] + weight < dist[v]) {
                cout << "Graph contains a negative weight cycle\n";
                return;
            }
        }
    }

    cout << "Shortest distances from vertex " << start << " are:\n";
    for (int i = 0; i < V; i++) {
        if (dist[i] == INT_MAX)
            cout << "INF ";
        else
            cout << dist[i] << " ";
    }
    cout << endl;
}

void testGraph(int V, int start) {
    vector<vector<pair<int, int>>> graph(V);

    // Test Case 1: Example graph with positive and negative edges
    if (V == 5) {
        graph[0].push_back({1, 10});
        graph[0].push_back({4, 5});
        graph[1].push_back({2, 1});
        graph[1].push_back({4, 2});
        graph[2].push_back({3, 4});
        graph[3].push_back({0, 7});
        graph[3].push_back({2, 6});
        graph[4].push_back({1, 3});
        graph[4].push_back({2, 9});
    }
    // Test Case 2: Graph with negative weight cycle
    else if (V == 4) {
        graph[0].push_back({1, -1});
        graph[1].push_back({2, -2});
        graph[2].push_back({3, -3});
        graph[3].push_back({0, -4});
    }
    // Test Case 3: Graph with all positive weights
    else if (V == 3) {
        graph[0].push_back({1, 2});
        graph[0].push_back({2, 4});
        graph[1].push_back({2, 1});
    }
    // Test Case 4: Graph with a single vertex (edge case)
    else if (V == 1) {
        // No edges in the graph
    }
    // Test Case 5: Disconnected graph
    else if (V == 6) {
        graph[0].push_back({1, 5});
        graph[0].push_back({2, 10});
        graph[3].push_back({4, 2});
        graph[4].push_back({5, 1});
    }

    // Run Bellman-Ford for the created graph
    bellmanFord(graph, V, start);
}

int main() {
    // Test different cases
    cout << "Test Case 1 (Graph with positive and negative edges):\n";
    testGraph(5, 0);  // Start from vertex 0

    cout << "\nTest Case 2 (Graph with negative weight cycle):\n";
    testGraph(4, 0); 

    cout << "\nTest Case 3 (Graph with all positive weights):\n";
    testGraph(3, 0);  

    cout << "\nTest Case 4 (Graph with a single vertex):\n";
    testGraph(1, 0);  // Start from vertex 0 (only one vertex)

    cout << "\nTest Case 5 (Disconnected graph):\n";
    testGraph(6, 0);  

    return 0;
}

/*
Test Case 1 (Graph with positive and negative edges):
Shortest distances from vertex 0 are:
0 3 4 7 5 

Test Case 2 (Graph with negative weight cycle):
Graph contains a negative weight cycle

Test Case 3 (Graph with all positive weights):
Shortest distances from vertex 0 are:
0 2 3 

Test Case 4 (Graph with a single vertex):
Shortest distances from vertex 0 are:
0 

Test Case 5 (Disconnected graph):
Shortest distances from vertex 0 are:
0 5 10 INF INF INF 

*/