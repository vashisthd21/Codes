#include <bits/stdc++.h>
using namespace std;

void solve() {
    int n,k;
    cin>>n>>k;
    string s;
    cin>>s;
    unordered_map<char,int> freq;
    for(char c:s){
        freq[c]++;
    }
    int count = 0;
    for(auto p : freq){
        if(p.second % 2 == 1)count++;
    }
    if(count - 1 <= k){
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