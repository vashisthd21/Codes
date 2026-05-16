#include<iostream>
using namespace std;
// void solve(){
    
// }
int main(){
    int t;
    cin>>t;
    while(t>0){
        int n;
    cin>>n;
    int i = 1,j= n-1;
    int count = 0;
    while(i<j){
        count++;
        i++;
        j--;
    }
    cout<<count<<endl;
    t--;
    }
    return 0;
}