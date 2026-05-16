#include <bits/stdc++.h>
using namespace std;

void solve() {
    long long n,k,x;
    cin>>n>>k>>x;
    // target -> x
    long long minSum = k*(k+1)/2;
    long long maxSum = k*n - k*(k-1)/2;
    if((x >= minSum && x <= maxSum)){
        cout<<"YES"<<endl;
        return ;
    }
    cout<<"NO"<<endl;
    return;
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