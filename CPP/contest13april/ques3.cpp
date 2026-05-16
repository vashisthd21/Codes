#include<iostream>
#include<vector>
#include<unordered_map>
using namespace std;
int main(){
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        vector<int> m(2*n +1);
        int size = 2*n +1;
        unordered_map<int,int> visited;
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=n;j++){
                int val;
                cin>>val;
                m[i+j] = val;
                visited[val] = 1;
            }
        }
        for(int i = 1;i<= 2*n;i++){
            if(visited[i] == 0){
                cout<<i<<" ";
                break;
            }
        }
        for(int i = 1;i<=2*n;i++){
            if(visited[m[i]] == 1 && m[i] != 0){
                cout<<m[i]<<" ";
                visited[m[i]] = 0;
                
            }

        }
        cout<<endl;
    }
}