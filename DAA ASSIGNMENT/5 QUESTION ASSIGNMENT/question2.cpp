#include <bits/stdc++.h>
using namespace std;

// Structure to represent an edge in the graph
struct Edge {
   int src, dest, weight;
};

// Bellman-Ford algorithm to detect negative weight cycle
bool bellmanFord(int V, int E, vector<Edge>& edges, int src) {
   vector<int> dist(V, INT_MAX);  // Distance array
   dist[src] = 0;  // Distance to the source is zero

   // Relax all edges |V| - 1 times
   for (int i = 0; i < V - 1; i++) {
       for (int j = 0; j < E; j++) {
           int u = edges[j].src;
           int v = edges[j].dest;
           int weight = edges[j].weight;
           if (dist[u] != INT_MAX && dist[u] + weight < dist[v]) {
               dist[v] = dist[u] + weight;
           }
       }
   }

   // Check for negative-weight cycles
   for (int j = 0; j < E; j++) {
       int u = edges[j].src;
       int v = edges[j].dest;
       int weight = edges[j].weight;
       if (dist[u] != INT_MAX && dist[u] + weight < dist[v]) {
           cout << "Graph contains a negative weight cycle." << endl;
           return true;
       }
   }

   cout << "No negative weight cycle detected." << endl;
   return false;
}

int main() {
   int V = 5;  // Number of vertices in graph
   int E = 8;  // Number of edges in graph

   // Edges of the graph (source, destination, weight)
   vector<Edge> edges = {
       {0, 1, -1},
       {0, 2, 4},
       {1, 2, 3},
       {1, 3, 2},
       {1, 4, 2},
       {3, 2, 5},
       {3, 1, 1},
       {4, 3, -3}
   };

   // Run Bellman-Ford from source vertex 0
   bellmanFord(V, E, edges, 0);

   return 0;
}
