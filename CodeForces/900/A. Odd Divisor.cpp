#include <bits/stdc++.h>
using namespace std;

void solve() {
    long long n;
    cin>>n;
    if(n%2 == 1){
        cout<<"YES"<<endl;
        return ;
    }
    while(n%2 == 0){
        n = n/2;
    }
    if(n>1){
        cout<<"YES"<<endl;
        return ;
    }
    cout<<"NO"<<endl;
    return ;
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(NULL);
    int t;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}