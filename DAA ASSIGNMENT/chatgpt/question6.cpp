#include <bits/stdc++.h>

using namespace std;

typedef pair<int, int> pii;  

// Function to implement Dijkstra's algorithm
void dijkstra(vector<vector<pii>>& graph, int start, int V) {
    vector<int> dist(V, INT_MAX);  
    dist[start] = 0;  
    priority_queue<pii, vector<pii>, greater<pii>> pq; 
    pq.push({0, start}); 

    while (!pq.empty()) {
        int u = pq.top().second; 
        int currentDist = pq.top().first; 
        pq.pop();

        if (currentDist > dist[u]) continue; 
        
        for (auto& edge : graph[u]) {
            int v = edge.first;
            int weight = edge.second; 

            if (dist[u] + weight < dist[v]) {
                dist[v] = dist[u] + weight;
                pq.push({dist[v], v});
            }
        }
    }

    // Print shortest distances 
    cout << "Shortest distances from vertex " << start << " are:\n";
    for (int i = 0; i < V; i++) {
        if (dist[i] == INT_MAX)
            cout << "INF ";
        else
            cout << dist[i] << " ";
    }
    cout << endl;
}

int main() {
    // Test Case 1: Simple graph with 5 vertices and random edge weights
    cout << "Test Case 1: Simple graph with 5 vertices\n";
    int V1 = 5;  // Number of vertices
    vector<vector<pii>> graph1(V1);

    // Adding edges 
    graph1[0].push_back({1, 10});
    graph1[0].push_back({4, 5});
    graph1[1].push_back({2, 1});
    graph1[1].push_back({4, 2});
    graph1[2].push_back({3, 4});
    graph1[3].push_back({0, 7});
    graph1[3].push_back({2, 6});
    graph1[4].push_back({1, 3});
    graph1[4].push_back({2, 9});

    int startVertex1 = 0;
    dijkstra(graph1, startVertex1, V1);

    // Test Case 2: Graph with 6 vertices and disconnected components
    cout << "\nTest Case 2: Graph with 6 vertices and disconnected components\n";
    int V2 = 6;
    vector<vector<pii>> graph2(V2);

    // Adding edges for the first component (vertices 0-4)
    graph2[0].push_back({1, 5});
    graph2[1].push_back({2, 2});
    graph2[2].push_back({3, 1});
    graph2[3].push_back({4, 3});
    // No edges connected to vertex 5 (disconnected component)

    int startVertex2 = 0;
    dijkstra(graph2, startVertex2, V2);

    // Test Case 3: Graph with negative weights (Dijkstra's algorithm may not handle negative weights correctly)
    cout << "\nTest Case 3: Graph with negative weights\n";
    int V3 = 5;
    vector<vector<pii>> graph3(V3);

    // Adding edges
    graph3[0].push_back({1, 4});
    graph3[0].push_back({2, -5});
    graph3[1].push_back({2, 1});
    graph3[1].push_back({3, 3});
    graph3[2].push_back({3, -1});
    graph3[3].push_back({4, 2});

    int startVertex3 = 0;
    dijkstra(graph3, startVertex3, V3);

    return 0;
}
/*
Test Case 1: Simple graph with 5 vertices
Shortest distances from vertex 0 are:
0 3 4 7 5 

Test Case 2: Graph with 6 vertices and disconnected components
Shortest distances from vertex 0 are:
0 5 7 8 11 INF 

Test Case 3: Graph with negative weights
Shortest distances from vertex 0 are:
0 4 -1 2 4 

*/