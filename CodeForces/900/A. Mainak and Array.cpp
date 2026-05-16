#include <bits/stdc++.h>
using namespace std;

int solve() {
    int n;
    cin>>n;
    vector<int> a(n);
    for(int i = 0;i<n;i++){
        cin>>a[i];
    }
    int index = -1;
    int maxi = INT_MIN;
    for(int i = 0;i<n;i++){
        if(maxi <= a[i]){
            maxi = a[i];
            index = i;
        }
    }
    int mini = a[0];
    for(int i = 0;i<index;i++){
        mini = min(mini,a[i]);
    }
    return maxi - mini;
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