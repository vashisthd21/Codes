#include<iostream>
#include<vector>
using namespace std;

vector<int> calculatePrefixSum(vector<int>& arr) {
    int n = arr.size();
    vector<int> prefixSum(n);

    prefixSum[0] = arr[0];

    for (int i = 1; i < n; i++) {
        prefixSum[i] = prefixSum[i-1] + arr[i];
    }

    return prefixSum;
}

int main() {
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    vector<int> arr(n);
    cout << "Enter elements of the array:" << endl;
    for (int i = 0; i < n; i++) {
        cout << "Enter arr[" << i << "]: ";
        cin >> arr[i];
    }

    vector<int> prefixSum = calculatePrefixSum(arr);

    cout << "Prefix sum array is: ";
    for (int num : prefixSum) {
        cout << num << " ";
    }

    return 0;
}
