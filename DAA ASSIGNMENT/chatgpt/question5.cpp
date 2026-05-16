#include<bits/stdc++.h>

using namespace std;
using namespace std::chrono;

class Edge {
public:
    int src, dest, weight;
    Edge(int s, int d, int w) : src(s), dest(d), weight(w) {}
};

// Comparison function to sort edges by weight
bool compareEdge(const Edge& e1, const Edge& e2) {
    return e1.weight < e2.weight;
}

// Graph class for Prim's and Kruskal's MST algorithms
class Graph {
public:
    int V;
    vector<Edge> edges;  // For Kruskal's
    vector<vector<pair<int, int>>> adjList;  // For Prim's

    Graph(int V) : V(V) {
        adjList.resize(V);
    }

    // Add edge for both Kruskal's and Prim's representations
    void addEdge(int u, int v, int weight) {
        edges.push_back(Edge(u, v, weight));
        adjList[u].push_back(make_pair(v, weight));
        adjList[v].push_back(make_pair(u, weight));
    }

    // Find function for Union-Find (with path compression)
    int findParent(vector<int>& parent, int u) {
        if (parent[u] != u)
            parent[u] = findParent(parent, parent[u]);
        return parent[u];
    }

    // Union function for Union-Find (with union by rank)
    void unionSets(vector<int>& parent, vector<int>& rank, int u, int v) {
        int rootU = findParent(parent, u);
        int rootV = findParent(parent, v);

        if (rootU != rootV) {
            if (rank[rootU] > rank[rootV])
                parent[rootV] = rootU;
            else if (rank[rootU] < rank[rootV])
                parent[rootU] = rootV;
            else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }
        }
    }

    // Kruskal's MST Algorithm
    void kruskalMST() {
        vector<int> parent(V), rank(V, 0);
        for (int i = 0; i < V; i++)
            parent[i] = i;

        sort(edges.begin(), edges.end(), compareEdge);
        vector<Edge> mst;
        int mstWeight = 0;

        for (Edge& edge : edges) {
            int u = edge.src;
            int v = edge.dest;

            int rootU = findParent(parent, u);
            int rootV = findParent(parent, v);

            if (rootU != rootV) {
                mst.push_back(edge);
                mstWeight += edge.weight;
                unionSets(parent, rank, rootU, rootV);
            }
        }

        cout << "Kruskal's MST Weight: " << mstWeight << endl;
        for (Edge& edge : mst)
            cout << edge.src << " - " << edge.dest << " : " << edge.weight << endl;
    }

    // Prim's MST Algorithm
    void primMST() {
        vector<int> key(V, INT_MAX), parent(V, -1);
        vector<bool> inMST(V, false);
        priority_queue<pair<int, int>, vector<pair<int, int>>, greater<>> pq;

        pq.push({0, 0});  // {weight, vertex}
        key[0] = 0;

        int mstWeight = 0;

        while (!pq.empty()) {
            pair<int, int> top = pq.top();
            int weight = top.first;
            int u = top.second;
            pq.pop();

            if (inMST[u]) continue;

            inMST[u] = true;
            mstWeight += weight;

            for (const auto& v_w : adjList[u]) {
                int v = v_w.first;
                int w = v_w.second;
                if (!inMST[v] && w < key[v]) {
                    key[v] = w;
                    pq.push({w, v});
                }
            }
        }

        cout << "Prim's MST Weight: " << mstWeight << '\n';
    }
};

// Function to analyze and test both algorithms
void analyzeGraph(int V, vector<pair<int, int>> edges) {
    Graph graph(V);

    // Add edges based on the input parameter
    for (auto& e : edges) {
        graph.addEdge(e.first, e.second, rand() % 10 + 1);  // Random weights between 1 and 10
    }

    cout << "Testing Kruskal's Algorithm:" << endl;
    auto start = high_resolution_clock::now();
    graph.kruskalMST();
    auto end = high_resolution_clock::now();
    cout << "Kruskal's Execution Time: " << duration_cast<microseconds>(end - start).count() << " µs" << endl;

    cout << "\nTesting Prim's Algorithm:" << endl;
    start = high_resolution_clock::now();
    graph.primMST();
    end = high_resolution_clock::now();
    cout << "Prim's Execution Time: " << duration_cast<microseconds>(end - start).count() << " µs" << endl;
}

int main() {
    // Test Case 1: Simple graph
    cout << "Test Case 1: Simple Graph\n";
    analyzeGraph(5, {{0, 1}, {0, 2}, {1, 2}, {1, 3}, {2, 3}, {3, 4}});

    // Test Case 2: Disconnected graph
    cout << "\nTest Case 2: Disconnected Graph\n";
    analyzeGraph(6, {{0, 1}, {1, 2}, {3, 4}});

    // Test Case 3: Dense graph
    cout << "\nTest Case 3: Dense Graph\n";
    analyzeGraph(6, {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {1, 4}, {2, 3}, {3, 5}, {4, 5}});

    return 0;
}
