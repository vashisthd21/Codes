#include <iostream>
#include <vector>
using namespace std;

void dfs(int node, vector<vector<int> >& adjList, vector<int>& vis) {
    vis[node] = 1;
    cout << node << " ";

    for (auto it : adjList[node]) {
        if (!vis[it]) {
            dfs(it, adjList, vis);
        }
    }
}

int main() {
    int n, edges;
    cout << "Enter number of nodes: ";
    cin >> n;

    vector<vector<int> > adjList(n);

    cout << "Enter number of edges: ";
    cin >> edges;

    cout << "Enter edges (u v):" << endl;
    for (int i = 0; i < edges; i++) {
        int u, v;
        cin >> u >> v;
        adjList[u].push_back(v);
        adjList[v].push_back(u); 
    }

    vector<int> vis(n, 0);
    int start;
    cout << "Enter starting node: ";
    cin >> start;

    cout << "DFS Traversal: ";
    dfs(start, adjList, vis);
    cout << endl;
}