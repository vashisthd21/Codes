#include <bits/stdc++.h>
using namespace std;

int solve() {
    long long n,k;
    cin>>n>>k;
    vector<long long> a(n);
    for(int i = 0;i<n;i++){
        cin>>a[i];
    }
    priority_queue<int> pq;
    sort(a.begin(),a.end());
    int count = 1;
    for(int i = 1;i<n;i++){
        if(a[i]-a[i-1] <= k){
            count++;
        }
        else{
            pq.push(count);
            count = 1;
        }
    }
    pq.push(count);
    return n - pq.top();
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