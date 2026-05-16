#include <iostream>
#include <vector>
#include <stack>
using namespace std;

void inputRAG(int m, int n, vector<vector<int>>& requestEdges, vector<vector<int>>& assignmentEdges) {
    cout << "Enter the Request edges (P -> R) for RAG:\n";
    for (int i = 1; i <= m; i++) {
        cout << "Process " << i << " is requesting resources (enter resource IDs or -1 to stop): ";
        int r;
        while (true) {
            cin >> r;
            if (r == -1) break;
            if (r > 0 && r <= n) {
                requestEdges[i].push_back(r);
            } else {
                cout << "Invalid resource ID. Please enter again: ";
            }
        }
    }

    cout << "Enter the Assignment edges (R → P) for RAG:\n";
    for (int i = 1; i <= n; i++) {
        cout << "Resource " << i << " is assigned to processes (enter process IDs or -1 to stop): ";
        int p;
        while (true) {
            cin >> p;
            if (p == -1) break;
            if (p > 0 && p <= m) {
                assignmentEdges[i].push_back(p);
            } else {
                cout << "Invalid process ID. Please enter again: ";
            }
        }
    }
}

void convertToWFG(int m, vector<vector<int>>& requestEdges, vector<vector<int>>& assignmentEdges, vector<vector<int>>& waitForGraph) {
    for (int i = 1; i <= m; i++) {
        for (int r : requestEdges[i]) {
            for (int p : assignmentEdges[r]) {
                if (i != p) {
                    waitForGraph[i].push_back(p);
                }
            }
        }
    }
}

bool hasCycle(int node, vector<vector<int>>& waitForGraph, vector<bool>& visited, vector<bool>& inStack) {
    visited[node] = true;
    inStack[node] = true;
    for (int neighbor : waitForGraph[node]) {
        if (!visited[neighbor] && hasCycle(neighbor, waitForGraph, visited, inStack)) {
            return true;
        } else if (inStack[neighbor]) {
            return true;
        }
    }
    inStack[node] = false;
    return false;
}

bool detectDeadlock(vector<vector<int>>& waitForGraph, int m) {
    vector<bool> visited(m, false);
    vector<bool> inStack(m, false);
    for (int i = 1; i <= m; i++) {
        if (!visited[i]) {
            if (hasCycle(i, waitForGraph, visited, inStack)) {
                return true;
            }
        }
    }
    return false;
}

void printWFG(int m, const vector<vector<int>>& waitForGraph) {
    cout << "\nWait-for Graph (Processes as nodes):\n";
    for (int i = 1; i <= m; i++) {
        cout << "Process " << i << " is waiting for: ";
        if (waitForGraph[i].empty()) {
            cout << "No other processes are waiting for it.\n";
        } else {
            for (int neighbor : waitForGraph[i]) {
                cout << neighbor << " ";
            }
            cout << "\n";
        }
    }
}

int main() {
    int m, n;
    cout << "Enter number of processes: ";
    cin >> m;
    cout << "Enter number of resources: ";
    cin >> n;
    vector<vector<int>> requestEdges(m+1);   
    vector<vector<int>> assignmentEdges(n+1);

    inputRAG(m, n, requestEdges, assignmentEdges);

    vector<vector<int>> waitForGraph(m+1);  
    convertToWFG(m, requestEdges, assignmentEdges, waitForGraph);
    
    printWFG(m, waitForGraph);

    if (detectDeadlock(waitForGraph, m)) {
        cout << "\nDeadlock detected in the system.\n";
    } else {
        cout << "\nNo deadlock detected.\n";
    }

    return 0;
}
