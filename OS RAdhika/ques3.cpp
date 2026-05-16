#include <iostream>
#include <vector>
#include <map>
#include <queue>
#include <set>
using namespace std;

vector<string> resources;
map<string, int> resourceInstances;
vector<string> processes;

map<string, vector<string>> allocation;
map<string, vector<string>> request;   

map<string, vector<string>> graph; 

void buildGraph() {
    graph.clear();

    for (const auto& [proc, resList] : allocation) {
        for (const string& res : resList) {
            graph[res].push_back(proc); 
        }
    }

    for (const auto& [proc, resList] : request) {
        for (const string& res : resList) {
            graph[proc].push_back(res); 
        }
    }
}

void displayGraph() {
    cout << "\n--- Resource Allocation Graph ---\n";
    for (const auto& [node, neighbors] : graph) {
        cout << node << " -> ";
        for (const string& n : neighbors)
            cout << n << " ";
        cout << "\n";
    }
}

// for deadlock detection
bool dfsCycle(string node, map<string, bool>& visited, map<string, bool>& recStack) {
    visited[node] = true;
    recStack[node] = true;

    for (const string& neighbor : graph[node]) {
        if (!visited[neighbor] && dfsCycle(neighbor, visited, recStack))
            return true;
        else if (recStack[neighbor])
            return true;
    }

    recStack[node] = false;
    return false;
}

bool detectDeadlock() {
    map<string, bool> visited, recStack;

    for (const auto& [node, _] : graph) {
        if (!visited[node]) {
            if (dfsCycle(node, visited, recStack))
                return true;
        }
    }
    return false;
}

void takeInput() {
    int n;

    // Input resources
    cout << "Enter number of resources: ";
    cin >> n;
    resources.resize(n);
    for (int i = 0; i < n; ++i) {
        cout << "Enter name of resource " << i + 1 << ": ";
        cin >> resources[i];
        cout << "Enter instances of " << resources[i] << ": ";
        cin >> resourceInstances[resources[i]];
    }

    // Input processes
    cout << "Enter number of processes: ";
    cin >> n;
    processes.resize(n);
    for (int i = 0; i < n; ++i) {
        cout << "Enter name of process " << i + 1 << ": ";
        cin >> processes[i];
    }

    // Allocation
    cout << "\nEnter allocated resources for each process:\n";
    for (const string& proc : processes) {
        int k;
        cout << "How many resources are allocated to " << proc << "? ";
        cin >> k;
        vector<string> temp(k);
        cout << "Enter resource names: ";
        for (int i = 0; i < k; ++i) cin >> temp[i];
        allocation[proc] = temp;
    }

    // Request
    cout << "\nEnter requested resources for each process:\n";
    for (const string& proc : processes) {
        int k;
        cout << "How many resources are requested by " << proc << "? ";
        cin >> k;
        vector<string> temp(k);
        cout << "Enter resource names: ";
        for (int i = 0; i < k; ++i) cin >> temp[i];
        request[proc] = temp;
    }
}

int main() {
    takeInput();

    buildGraph();
    displayGraph();

    if (detectDeadlock())
        cout << "\n Deadlock Detected in the System!\n";
    else
        cout << "\n No Deadlock Detected.\n";

    return 0;
}
