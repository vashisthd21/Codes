#include<iostream>
#include<unordered_map>
#include <vector>
#include <queue>
using namespace std;
void bfs(int start,unordered_map<int,vector<int>>& adjList, vector<int>& vis){
    queue<int> q;
    q.push(start);
    vis[start] = 1;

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
    
}
int main(){
    int nodes;
    cout<<"Enter no. of nodes : ";
    cin>>nodes;
    unordered_map<int,vector<int>> adjList;
    int edges;
    cout<<"Enter no. of edges : ";
    cin>>edges;
    if(edges == 0){
        int start;
        cout<<"Enter starting node : ";
        cin>>start;
        cout<<"BFS Traversal is : "<<start<<endl;
        cout<<"DFS Traversal is : "<<start<<endl;
    }
    else{
        cout<<"Enter edges like (u,v) : " <<endl;
        for(int i = 0;i<edges;i++){
            int u,v;
            cin>>u>>v;
            adjList[u].push_back(v);
            adjList[v].push_back(u); 
        }
        vector<int> vis(nodes,0);
        int start;
        cout<<"Enter starting node : ";
        cin>>start;
        
        cout << "BFS Traversal: ";
        bfs(start,adjList,vis);
        for(int i = 0;i<nodes;i++){
            if(!vis[i]){
                bfs(i,adjList,vis);
            }
        }
        cout << endl;
    }
    return 0;
}