#include <bits/stdc++.h>

using namespace std;
using namespace std::chrono;

// Graph class to handle different types of graphs (sparse, dense, weighted, unweighted)
class Graph {
public:
    int V; // Number of vertices
    unordered_map<int, vector<pair<int, int>>> adjList; // Adjacency list with weights

    Graph(int V) : V(V) {}

    // Add edge for unweighted graphs
    void addEdge(int u, int v) {
        adjList[u].push_back({v, 1});
        adjList[v].push_back({u, 1}); // Undirected graph
    }

    // Add edge for weighted graphs
    void addEdge(int u, int v, int weight) {
        adjList[u].push_back({v, weight});
        adjList[v].push_back({u, weight});
    }

    // Breadth-First Search
    void BFS(int start) {
        vector<bool> visited(V, false);
        queue<int> q;
        q.push(start);
        visited[start] = true;

        cout << "BFS order: ";
        while (!q.empty()) {
            int node = q.front();
            q.pop();
            cout << node << " ";

            for (auto& neighbor : adjList[node]) {
                int v = neighbor.first;
                if (!visited[v]) {
                    visited[v] = true;
                    q.push(v);
                }
            }
        }
        cout << endl;
    }

    // Depth-First Search
    void DFS(int start) {
        vector<bool> visited(V, false);
        stack<int> s;
        s.push(start);

        cout << "DFS order: ";
        while (!s.empty()) {
            int node = s.top();
            s.pop();

            if (!visited[node]) {
                visited[node] = true;
                cout << node << " ";
            }

            for (auto& neighbor : adjList[node]) {
                int v = neighbor.first;
                if (!visited[v]) {
                    s.push(v);
                }
            }
        }
        cout << endl;
    }
};

// Utility to generate sparse and dense graphs
void generateGraph(Graph& graph, bool isSparse, bool isWeighted) {
    random_device rd;
    mt19937 gen(rd());
    uniform_int_distribution<> dis(1, 100); // Range for weights

    int edges = isSparse ? graph.V : graph.V * (graph.V - 1) / 2;

    for (int i = 0; i < edges; i++) {
        int u = rand() % graph.V;
        int v = rand() % graph.V;
        int weight = isWeighted ? dis(gen) : 1;

        if (isWeighted) graph.addEdge(u, v, weight);
        else graph.addEdge(u, v);
    }
}

// Function to analyze BFS and DFS on different graph types
void analyzeGraph(int V) {
    cout << "Analyzing with V = " << V << endl;

    // Sparse, Unweighted Graph
    Graph sparseUnweighted(V);
    generateGraph(sparseUnweighted, true, false);
    auto start = high_resolution_clock::now();
    sparseUnweighted.BFS(0);
    auto end = high_resolution_clock::now();
    cout << "Sparse Unweighted BFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    start = high_resolution_clock::now();
    sparseUnweighted.DFS(0);
    end = high_resolution_clock::now();
    cout << "Sparse Unweighted DFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    // Dense, Unweighted Graph
    Graph denseUnweighted(V);
    generateGraph(denseUnweighted, false, false);
    start = high_resolution_clock::now();
    denseUnweighted.BFS(0);
    end = high_resolution_clock::now();
    cout << "Dense Unweighted BFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    start = high_resolution_clock::now();
    denseUnweighted.DFS(0);
    end = high_resolution_clock::now();
    cout << "Dense Unweighted DFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    // Sparse, Weighted Graph
    Graph sparseWeighted(V);
    generateGraph(sparseWeighted, true, true);
    start = high_resolution_clock::now();
    sparseWeighted.BFS(0);
    end = high_resolution_clock::now();
    cout << "Sparse Weighted BFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    start = high_resolution_clock::now();
    sparseWeighted.DFS(0);
    end = high_resolution_clock::now();
    cout << "Sparse Weighted DFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    // Dense, Weighted Graph
    Graph denseWeighted(V);
    generateGraph(denseWeighted, false, true);
    start = high_resolution_clock::now();
    denseWeighted.BFS(0);
    end = high_resolution_clock::now();
    cout << "Dense Weighted BFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;

    start = high_resolution_clock::now();
    denseWeighted.DFS(0);
    end = high_resolution_clock::now();
    cout << "Dense Weighted DFS Time: " << duration_cast<microseconds>(end - start).count() << "µs" << endl;
}

int main() {
    // Analyze with different graph sizes
    analyzeGraph(100);
    analyzeGraph(500);
    analyzeGraph(1000);

    return 0;
}
