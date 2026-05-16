#include <bits/stdc++.h>
using namespace std;
int breakStick(int i){
    if(i == 1){
        return 0;
    }
    if(i % 2 == 0){
        return 1+breakStick(i/2) + breakStick(i/2);
    }
    else{
        return 1+breakStick(i/2 + 1) + breakStick(i/2);
    }
}
int solve(){
    int n;
    cin>>n;
    std::vector<int> arr(n);
    for(int i =0;i<n;i++){
        cin>>arr[i];
    }
    int count = 0;
    for(int i:arr){
        count += breakStick(i);
    }
    return count;
}
int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        cout<<solve()<<endl;
    }
    return 0;
}
