#include<iostream>
#include<vector>
#include<unordered_set>
using namespace std;
int main(){
    int n;
    cin>>n;
    int p,q;
    cin>>p;
    vector<int> a(p);
    for(int i=0;i<p;i++){
        cin>>a[i];
    }
    cin>>q;
    vector<int> b(q);
    for(int i=0;i<q;i++){
        cin>>b[i];
    }
    unordered_set<int> s;
    for(int i : a){
        s.insert(i);
    }
    for(int i : b){
        s.insert(i);
    }
    if(n == s.size()){
        cout<<"I become the guy."<<endl;
    }
    else{
        cout<<"Oh, my keyboard!"<<endl;
    }
    return 0;
    
}