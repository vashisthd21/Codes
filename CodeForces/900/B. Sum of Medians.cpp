#include <bits/stdc++.h>
using namespace std;

long long solve() {
    int n,k;
    cin>>n>>k;
    vector<long long> a(n*k);
    for(int i = 0;i<n*k;i++){
        cin>>a[i];
    } 
    long long sum = 0;
    vector<long long> ans;
    int val = n+1/2;
    int index = n*k;
    // val -= 1;
    val = n- val;
    while(k>0){
        sum += a[index - val];
        ans.push_back(a[index-val]);
        index = index - val;
        k--;
    }
    cout<<endl;
    return sum;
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