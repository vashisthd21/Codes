#include <iostream>
#include <vector>
using namespace std;

// Function to check if the current color assignment is safe
bool isSafe(int v, vector<vector<int>>& graph, vector<int>& color, int c) {
   for (int i = 0; i < graph.size(); i++) {
       if (graph[v][i] && color[i] == c) // Check adjacent vertices
           return false;
   }
   return true;
}

// Recursive utility function to solve the graph coloring problem
bool graphColoringUtil(vector<vector<int>>& graph, int m, vector<int>& color, int v) {
   if (v == graph.size())  // If all vertices are assigned a color
       return true;

   for (int c = 1; c <= m; c++) {  
       if (isSafe(v, graph, color, c)) {
           color[v] = c;  // Assign color c to vertex v

           // Recursively assign colors to the rest of the vertices
           if (graphColoringUtil(graph, m, color, v + 1))
               return true;

           color[v] = 0;  // Backtrack if no solution found
       }
   }
   return false;
}

// Function to solve the graph coloring problem using backtracking
bool graphColoring(vector<vector<int>>& graph, int m) {
   int V = graph.size();
   vector<int> color(V, 0);  // Initialize no color

   // Start with first vertex
   if (!graphColoringUtil(graph, m, color, 0)) {
       cout << "Solution does not exist with " << m << " colors." << endl;
       return false;
   }

   
   cout << "Solution with " << m << " colors:" << endl;
   for (int i = 0; i < V; i++) {
       cout << "Vertex " << i << " ---> Color " << color[i] << endl;
   }
   return true;
}

int main() {
   // Example graph represented as an adjacency matrix
   vector<vector<int>> graph = {
       {0, 1, 1, 1},
       {1, 1, 0, 0},
       {1, 1, 1, 0},
       {1, 0, 1, 0}
   };

   int m = 3;  
   graphColoring(graph, m);

   return 0;
}
