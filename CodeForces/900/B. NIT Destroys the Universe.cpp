#include <bits/stdc++.h>
using namespace std;

int solve() {
    int n;
    cin >> n;
    vector<long long> a(n);

    for (int i = 0; i < n; i++)
        cin >> a[i];

    int zeroCount = 0;
    for (auto x : a)
        if (x == 0) zeroCount++;

    if (zeroCount == n) return 0;  
    if (zeroCount == 0) return 1;   

    int segments = 0;
    if (a[0] != 0) segments++;
    for (int i = 1; i < n; i++) {
        if (a[i] != 0 && a[i-1] == 0)
            segments++;
    }

    return min(2, segments);
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t;
    cin >> t;
    while (t--) {
        cout << solve() << '\n';
    }
    return 0;
}
