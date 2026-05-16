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

        // Process nodes with zero in-degree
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

        // Check for cycles (if not all nodes were processed)
        if (result.size() != nodes.size()) {
            throw std::runtime_error("Graph contains a cycle, cannot perform topological sort.");
        }

        return result;
    }

    // Display graph (Adjacency list representation)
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
        // Test Case 1: Simple Directed Acyclic Graph (DAG)
        DAG dag1;
        dag1.addNode(1);
        dag1.addNode(2);
        dag1.addNode(3);
        dag1.addNode(4);
        dag1.addNode(5);

        dag1.addEdge(1, 2);
        dag1.addEdge(1, 3);
        dag1.addEdge(3, 4);
        dag1.addEdge(2, 4);
        dag1.addEdge(4, 5);

        std::cout << "Test Case 1: Graph adjacency list:\n";
        dag1.display();

        std::vector<int> topoOrder1 = dag1.topologicalSort();
        std::cout << "\nTopological Sort: ";
        for (int node : topoOrder1) {
            std::cout << node << " ";
        }
        std::cout << std::endl;

        // Test Case 2: Graph with a cycle (should throw an error)
        DAG dag2;
        dag2.addNode(1);
        dag2.addNode(2);
        dag2.addNode(3);
        dag2.addNode(4);

        dag2.addEdge(1, 2);
        dag2.addEdge(2, 3);
        dag2.addEdge(3, 4);
        dag2.addEdge(4, 1);  // This creates a cycle

        std::cout << "Test Case 2: Graph adjacency list (Cycle Detected):\n";
        dag2.display();

        std::vector<int> topoOrder2 = dag2.topologicalSort(); // This will throw an error
        std::cout << "\nTopological Sort: ";
        for (int node : topoOrder2) {
            std::cout << node << " ";
        }
        std::cout << std::endl;

    } catch (const std::runtime_error& e) {
        std::cout << "Error: " << e.what() << std::endl;
    }

    return 0;
}
