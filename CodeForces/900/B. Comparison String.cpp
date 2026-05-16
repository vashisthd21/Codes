#include <bits/stdc++.h>
using namespace std;

int solve() {
    int n;
    cin>>n;
    string s;
    cin>>s;
    int count = 1;
    priority_queue<int> pq;
    for(int i = 1;i<n;i++){
        if(s[i] == s[i-1]){
            count++;
        }
        else{
            pq.push(count);
            count = 1;
        }
    }
    pq.push(count);
    return pq.top() + 1;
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