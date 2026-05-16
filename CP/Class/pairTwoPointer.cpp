#include <iostream> 
#include <vector>
#include <unordered_map> 
#include <bits/stdc++.h>
using namespace std;

vector<int> pairSum(int n, int k, vector<int>& arr) { 
    vector<int> ans;
    vector<pair<int, int>> indexedArr;

    for (int i = 0; i < n; i++) {
        indexedArr.push_back({arr[i], i});
    }
    sort(indexedArr.begin(), indexedArr.end());

    cout << "Initial Array is: "; 
    for (int i = 0; i < n; i++) { 
        cout << arr[i] << " ";
    }
    cout << endl;

    cout << "Sorted Array is: "; 
    for (int i = 0; i < n; i++) {
        cout << indexedArr[i].first << " ";
    }
    cout << endl;

    int l = 0, r = n - 1; 
    while (l < r) {
        int sum = indexedArr[l].first + indexedArr[r].first; 
        if (sum == k) {
            ans.push_back(min(indexedArr[l].second, indexedArr[r].second) + 1); 
            ans.push_back(max(indexedArr[l].second, indexedArr[r].second) + 1); 
            return ans;
        } else if (sum < k) { 
            l++;
        } else {
            r--;
        }
    }   

    ans.push_back(-1); 
    return ans;
}

int main() {
    
    int n;
    cout << "Enter size of array : "; 
    cin >> n;
    vector<int> arr(n);
    cout << "Enter elements of array : "; 
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }
    int x;
    cout << "Enter target value : "; 
    cin >> x;
    vector<int> ans = pairSum(n, x, arr); 
    if (ans.size() == 2) {
        cout << "\nPair of indices: " << ans[0] - 1 << " " << ans[1] - 1 << endl;
    } else {
        cout << "No valid pair found!" << endl;
    }

    return 0;
}
