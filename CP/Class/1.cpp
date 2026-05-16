#include<iostream>
#include<vector>
using namespace std;

void findSubset(int target, int index, vector<int>& arr, vector<vector<bool>>& dp, vector<int>& subset) {
    if (target == 0) return;
    if (index == 0) {
        if (arr[index] == target) subset.push_back(arr[index]);
        return;
    }

    if (dp[index - 1][target]) {
        findSubset(target, index - 1, arr, dp, subset);
    } else if (target >= arr[index] && dp[index - 1][target - arr[index]]) {
        subset.push_back(arr[index]);
        findSubset(target - arr[index], index - 1, arr, dp, subset);
    } else {
        findSubset(target, index - 1, arr, dp, subset);
    }
}

int main()
{
    int n;
    cout << "Enter size of array: ";
    cin >> n;
    vector<int> arr(n);
    cout << "Enter elements of array:\n";
    for (int i = 0; i < n; i++) {
        cout << "Enter arr[" << i << "]: ";
        cin >> arr[i];
    }

    int sum = 0;
    for (int num : arr) sum += num;

    if (sum % 2 != 0) {
        cout << "Array can't be divided into two parts of equal sum.\n";
    } else {
        int target = sum / 2;
        vector<vector<bool>> dp(n, vector<bool>(target + 1, false));

        for (int i = 0; i < n; i++) {
            dp[i][0] = true;
        }
        if (arr[0] <= target) {
            dp[0][arr[0]] = true;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= target; j++) {
                bool notTaken = dp[i - 1][j];
                bool taken = false;
                if (arr[i] <= j) {
                    taken = dp[i - 1][j - arr[i]];
                }
                dp[i][j] = notTaken || taken;
            }
        }

        if (!dp[n - 1][target]) {
            cout << "Array can't be divided into two parts of equal sum.\n";
        } else {
            cout << "Array can be divided into two parts having equal sum.\n";

            vector<int> subarray1;
            findSubset(target, n - 1, arr, dp, subarray1);

            cout << "First Subarray: ";
            for (int num : subarray1) {
                cout << num << " ";
            }
            cout << "\n";

            vector<bool> used(n, false);
            for (int num : subarray1) {
                for (int i = 0; i < n; i++) {
                    if (arr[i] == num && !used[i]) {
                        used[i] = true;
                        break;
                    }
                }
            }

            cout << "Second Subarray: ";
            for (int i = 0; i < n; i++) {
                if (!used[i]) {
                    cout << arr[i] << " ";
                }
            }
            cout << "\n";
        }
    }

    return 0;
}
