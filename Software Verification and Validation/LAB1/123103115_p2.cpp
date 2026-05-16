#include<iostream>
#include<vector>
using namespace std;
void transpose(vector<vector<int>>& mat){
    int n = mat.size();
    int m = mat[0].size();
    for(int i = 0;i<n;i++){
        for(int j = i+1;j<m;j++){
            swap(mat[i][j],mat[j][i]);
        }
    }
    return ;
}
int main(){
    int n,m;
    cout<<"Enter no of rows : ";
    cin>>n;
    cout<<"Enter no of cols : ";
    cin>>m;
    vector<vector<int>> a(n,vector<int>(m));
    cout<<"Enter values of matrix ----------"<<endl;
    for(int i =0;i<n;i++){
        for(int j = 0;j<m;j++){
            cin>>a[i][j];
        }
    }
    transpose(a);
    cout<<"The matrix after transpose is -----------"<<endl;
    for(int i = 0;i<n;i++){
        for(int j = 0;j<m;j++){
            cout<<a[i][j]<< " ";
        }
        cout<<endl;
    }
    return 0;
}