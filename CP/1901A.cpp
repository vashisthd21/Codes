#include<iostream>
using namespace std;
void solve(){
    int n,x;
    cin>>n>>x;
    int arr[n];
    for(int i =0;i<n;i++){
        cin>>arr[i];
    }
    int right=x;
    int val = arr[0] - 0;
    for(int i = 1;i<n;i++){
        int val1 = arr[i]-arr[i-1];
        val = max(val,val1);
    }
    val = max(val,2*(right-arr[n-1]));
    cout<<val<<endl;
}
int main(){
    int t;
    cin>>t;
    while(t--){
        solve();
    }
}