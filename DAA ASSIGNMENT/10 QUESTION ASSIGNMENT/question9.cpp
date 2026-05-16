// #include <iostream>
// #include <vector>
// #include <stack>
// using namespace std;

// // Function to perform DFS and push the vertex to the stack after visiting all its neighbors
// void topologicalSortUtil(int v, vector<bool> &visited, stack<int> &Stack, const vector<vector<int>> &adj) {
//     // Mark the current node as visited
//     visited[v] = true;
    
//     // Recur for all the vertices adjacent to this vertex
//     for (int i : adj[v]) {
//         if (!visited[i]) {
//             topologicalSortUtil(i, visited, Stack, adj);
//         }
//     }

//     // Push current vertex to stack which stores the result
//     Stack.push(v);
// }

// // Function to perform topological sort
// void topologicalSort(int V, const vector<vector<int>> &adj) {
//     stack<int> Stack;
//     vector<bool> visited(V, false);

//     // Call the recursive helper function to store Topological Sort
//     // Starting from all vertices one by one
//     for (int i = 0; i < V; i++) {
//         if (!visited[i]) {
//             topologicalSortUtil(i, visited, Stack, adj);
//         }
//     }

//     // Print contents of stack (this gives the topological order)
//     cout << "Topological Sort: ";
//     while (!Stack.empty()) {
//         cout << Stack.top() << " ";
//         Stack.pop();
//     }
//     cout << endl;
// }

// int main() {
//     // Number of vertices in the graph
//     int V = 6;
    
//     // Adjacency list representation of the graph
//     vector<vector<int>> adj(V);

//     // Example graph edges (Directed Acyclic Graph)
//     adj[5].push_back(0);
//     adj[5].push_back(2);
//     adj[4].push_back(0);
//     adj[4].push_back(1);
//     adj[2].push_back(3);
//     adj[3].push_back(1);

//     // Function to perform topological sort
//     topologicalSort(V, adj);

//     return 0;
// }
#include <iostream>
#include <vector>
#include <stack>
#include <unordered_map>
#include <set>
#include <stdexcept>

class DAG {
private:
    std::unordered_map<int, std::vector<int>> adjList;
    std::set<int> nodes;

    bool dfs(int node, std::unordered_map<int, bool>& visited, 
             std::unordered_map<int, bool>& inRecursionStack) {
        if (inRecursionStack[node]) {
            return true;
        }

        if (visited[node]) {
            return false;
        }

        visited[node] = true;
        inRecursionStack[node] = true;

        for (int neighbor : adjList[node]) {
            if (dfs(neighbor, visited, inRecursionStack)) {
                return true;
            }
        }

        inRecursionStack[node] = false;
        return false;
    }

public:
    void addNode(int node) {
        nodes.insert(node);
    }

    void addEdge(int u, int v) {
        std::unordered_map<int, bool> visited;
        std::unordered_map<int, bool> inRecursionStack;

        adjList[u].push_back(v);

        for (int node : nodes) {
            if (!visited[node]) {
                if (dfs(node, visited, inRecursionStack)) {
                    adjList[u].pop_back();
                    throw std::runtime_error("Adding this edge would create a cycle.");
                }
            }
        }
    }

    std::vector<int> topologicalSort() {
        std::unordered_map<int, int> inDegree;
        std::vector<int> result;
        std::stack<int> zeroInDegreeNodes;

        for (int node : nodes) {
            inDegree[node] = 0;
        }

        for (const auto& pair : adjList) {
            for (int neighbor : pair.second) {
                inDegree[neighbor]++;
            }
        }

        for (int node : nodes) {
            if (inDegree[node] == 0) {
                zeroInDegreeNodes.push(node);
            }
        }

        while (!zeroInDegreeNodes.empty()) {
            int node = zeroInDegreeNodes.top();
            zeroInDegreeNodes.pop();
            result.push_back(node);

            for (int neighbor : adjList[node]) {
                if (--inDegree[neighbor] == 0) {
                    zeroInDegreeNodes.push(neighbor);
                }
            }
        }

        if (result.size() != nodes.size()) {
            throw std::runtime_error("Graph contains a cycle, cannot perform topological sort.");
        }

        return result;
    }

    void display() {
        for (const auto& pair : adjList) {
            std::cout << pair.first << ": ";
            for (int neighbor : pair.second) {
                std::cout << neighbor << " ";
            }
            std::cout << std::endl;
        }
    }
};

int main() {
    try {
        DAG dag;

        dag.addNode(1);
        dag.addNode(2);
        dag.addNode(3);
        dag.addNode(4);
        dag.addNode(5);

        dag.addEdge(1, 2);
        dag.addEdge(1, 3);
        dag.addEdge(3, 4);
        dag.addEdge(2, 4);
        dag.addEdge(4, 5);

        std::cout << "Graph adjacency list:\n";
        dag.display();

        std::vector<int> topoOrder = dag.topologicalSort();
        std::cout << "\nTopological Sort: ";
        for (int node : topoOrder) {
            std::cout << node << " ";
        }
        std::cout << std::endl;

    } catch (const std::runtime_error& e) {
        std::cout << "Error: " << e.what() << std::endl;
    }

    return 0;
}
