#include <bits/stdc++.h>
using namespace std;

int solve() {
    long long n;
    cin >> n;
    string s = to_string(n);
    int len = s.size();
    int ans = INT_MAX;

    vector<string> targets = {"00", "25", "50", "75"};

    for (string t : targets) {
        int pos2 = -1, pos1 = -1;
        for (int i = len - 1; i >= 0; i--) {
            if (s[i] == t[1]) {
                pos2 = i;
                break;
            }
        }
        if (pos2 == -1) continue;

        for (int i = pos2 - 1; i >= 0; i--) {
            if (s[i] == t[0]) {
                pos1 = i;
                break;
            }
        }
        if (pos1 == -1) continue;

        int deletions = (len - pos2 - 1) + (pos2 - pos1 - 1);
        ans = min(ans, deletions);
    }

    return (ans == INT_MAX ? -1 : ans);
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