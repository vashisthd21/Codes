#include <bits/stdc++.h>
using namespace std;

int solve() {
    int n;
    cin >> n;
    vector<int> arr(n);
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    // This will store the last occurrence of each element
    unordered_map<int, int> last_occurrence;
    // This will track the minimum number of distinct elements
    int distinct_blocks = 0;

    // We will traverse the array and try to identify distinct blocks
    for (int i = 0; i < n; i++) {
        // If we have seen this element before, check if we can merge it with the last occurrence
        if (last_occurrence.find(arr[i]) != last_occurrence.end()) {
            // If we find the element has appeared before, it means we can merge it with the previous block
            distinct_blocks--;
        }

        // Update the last occurrence of the current element
        last_occurrence[arr[i]] = i;

        // Each new element or merged block will form a new distinct block
        distinct_blocks++;
    }

    return distinct_blocks;
}

int main() {
    int t;
    cin >> t; // number of test cases
    while (t--) {
        cout << solve() << endl; // solve each test case and output the result
    }
    return 0;
}
