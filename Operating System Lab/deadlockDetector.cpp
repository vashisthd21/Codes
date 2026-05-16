#include <iostream>
#include <vector>
#include <unordered_map>

using namespace std;

class DeadlockDetector {
    int V;
    vector<vector<int>> adj;
    unordered_map<int, string> processNames;

public:
    DeadlockDetector(int vertices) : V(vertices), adj(vertices) {}

    void addEdge(int u, int v, const string& uName, const string& vName) {
        adj[u].push_back(v);
        processNames[u] = uName;
        processNames[v] = vName;
    }

    bool detectCycleUtil(int v, vector<bool>& visited, vector<bool>& recStack, vector<int>& path) {
        if (!visited[v]) {
            visited[v] = true;
            recStack[v] = true;
            path.push_back(v);

            for (int neighbor : adj[v]) {
                if (!visited[neighbor] && detectCycleUtil(neighbor, visited, recStack, path)) {
                    return true;
                } else if (recStack[neighbor]) {
                    path.push_back(neighbor);
                    return true;
                }
            }
        }
        recStack[v] = false;
        path.pop_back();
        return false;
    }

    void detectDeadlock() {
        vector<bool> visited(V, false);
        vector<bool> recStack(V, false);
        vector<int> path;

        for (int i = 0; i < V; i++) {
            if (detectCycleUtil(i, visited, recStack, path)) {
                cout << "Deadlock detected! Cycle: ";
                auto it = find(path.begin(), path.end(), path.back());
                while (it != path.end()) {
                    cout << processNames[*it] << " -> ";
                    ++it;
                }
                cout << processNames[path.back()] << endl;
                return;
            }
        }
        cout << "No Deadlock detected." << endl;
    }
};

int main() {
    int V, E;
    cout << "Enter number of processes/resources: ";
    cin >> V;
    cout << "Enter number of edges: ";
    cin >> E;

    DeadlockDetector dd(V);

    cout << "Enter edges (u v) and their names (uName vName):\n";
    for (int i = 0; i < E; i++) {
        int u, v;
        string uName, vName;
        cin >> u >> v >> uName >> vName;
        dd.addEdge(u, v, uName, vName);
    }

    dd.detectDeadlock();
    return 0;
}