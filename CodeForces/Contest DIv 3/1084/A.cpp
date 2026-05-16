#include <bits/stdc++.h>
using namespace std;

int solve() {
    int n;
    cin>>n;
    vector<int> a(n);
    for(int i = 0;i<n;i++)cin>>a[i];
    unordered_map<int,int> freq;
    for(int i : a){
        freq[i]++;
    }
    int ans = 0;
    for(auto p : freq){
        ans = max(ans,p.second);
    }
    return ans;
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(NULL);

    int t;
    cin >> t;
    while (t--) {
        cout << solve() << endl;
    }
    return 0;
}