#include <bits/stdc++.h>
using namespace std;

void solve() {
    int a, b, c;
    cin >> a >> b >> c;

    int na = 2*b - c;
    if (na > 0 && na % a == 0) {
        cout << "YES\n";
        return;
    }
    if ((a + c) % 2 == 0) {
        int nb = (a + c) / 2;
        if (nb > 0 && nb % b == 0) {
            cout << "YES\n";
            return;
        }
    }
    int nc = 2*b - a;
    if (nc > 0 && nc % c == 0) {
        cout << "YES\n";
        return;
    }

    cout << "NO\n";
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