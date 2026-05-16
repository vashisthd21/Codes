#include <iostream>
#include <vector>
#include <cmath>
#include <algorithm>

using namespace std;

string canReachOtherSide(int M, int N, vector<tuple<int, int, int>>& lamps) {
    vector<pair<double, double>> intervals;

    // Calculate the illumination range of each lamp
    for (auto& lamp : lamps) {
        int x, y, r;
        tie(x, y, r) = lamp;

        // Check if the lamp can reach the x-axis
        if (r >= abs(y)) {
            double reach = sqrt(r * r - y * y);
            intervals.push_back({x - reach, x + reach});
        }
    }

    // Sort intervals based on the starting position
    sort(intervals.begin(), intervals.end());

    double currentRight = 0.0;

    for (auto& interval : intervals) {
        double start = interval.first;
        double end = interval.second;

        // If the current rightmost point can't be connected to the next interval
        if (start > currentRight) {
            return "NO";
        }

        // Update the current rightmost point
        currentRight = max(currentRight, end);

        // If the current rightmost point reaches or exceeds M, return "YES"
        if (currentRight >= M) {
            return "YES";
        }
    }

    return "NO";
}

int main() {
    int T;
    cin >> T;

    while (T--) {
        int M, N;
        cin >> M >> N;

        vector<tuple<int, int, int>> lamps(N);
        for (int i = 0; i < N; ++i) {
            int X, Y, R;
            cin >> X >> Y >> R;
            lamps[i] = make_tuple(X, Y, R);
        }

        cout << canReachOtherSide(M, N, lamps) << endl;
    }

    return 0;
}
