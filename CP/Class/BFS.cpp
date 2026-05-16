#include <iostream>
#include <vector>
#include <queue>
using namespace std;

void bfs(int start, vector<vector<int> >& adjList, vector<int>& vis) {
    if(adjList.size() == 0){
        return;
    }
    queue<int> q;
    q.push(start);
    vis[start] = 1;

    cout << "BFS Traversal: ";
    while (!q.empty()) {
        int node = q.front();
        q.pop();
        cout << node << " ";

        for (auto it : adjList[node]) {
            if (!vis[it]) {
                vis[it] = 1;
                q.push(it);
            }
        }
    }
    cout << endl;
}

int main() {
    int n, edges;
    cout << "Enter number of nodes: ";
    cin >> n;

    vector<vector<int> > adjList(n);

    cout << "Enter number of edges: ";
    cin >> edges;
    if(edges != 0){
        cout << "Enter edges (u , v):" << endl;
        for (int i = 0; i < edges; i++) {
            int u, v;
            cin >> u >> v;
            adjList[u].push_back(v);
            adjList[v].push_back(u); 
        }
    }
    
    vector<int> vis(n, 0);
    int start;
    cout << "Enter starting node: ";
    cin >> start;

    bfs(start, adjList, vis);
}