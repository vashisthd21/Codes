#include<iostream>
#include<vector>
using namespace std;

bool equalSum(int target, int index, vector<int>& arr, vector<vector<int>>& dp)
{
    if(target == 0) return true;
    if(index == 0) return arr[0] == target;
    
    if(dp[index][target] != -1) return dp[index][target];

    bool notTaken = equalSum(target, index - 1, arr, dp);
    bool taken = false;
    if(target >= arr[index])
    {
        taken = equalSum(target - arr[index], index - 1, arr, dp);
    }

    return dp[index][target] = taken || notTaken;
}

void findSubset(int target, int index, vector<int>& arr, vector<vector<int>>& dp, vector<int>& subset)
{
    while(index >= 0 && target > 0)
    {
        if(index == 0 && arr[index] == target)
        {
            subset.push_back(arr[index]);
            break;
        }

        if(dp[index-1][target] == 1) 
        {
            index--;
        }
        else
        {
            subset.push_back(arr[index]);
            target -= arr[index];
            index--;
        }
    }
}

int main()
{
    int n;
    cout<<"Enter size of array: ";
    cin>>n;
    vector<int> arr(n);
    cout<<"Enter elements of array:\n";
    for(int i = 0; i < n; i++)
    {
        cout<<"Enter arr["<<i<<"]: ";
        cin>>arr[i];
    } 

    int sum = 0;
    for (int num : arr) 
        sum += num;
    
    if(sum % 2 != 0) 
    {
        cout << "Array can't be divided into two parts of equal sum.";
    }
    else
    {
        int k = sum / 2;
        vector<vector<int>> dp(n, vector<int>(k + 1, -1));
        
        // Base case for dynamic programming
        for (int i = 0; i < n; i++) dp[i][0] = true; // sum of 0 is always possible
        
        // Fill the DP table
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= k; j++) {
                if (arr[i] <= j)
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - arr[i]];
                else
                    dp[i][j] = dp[i - 1][j];
            }
        }

        if(dp[n-1][k])
        {
            cout << "Array can be divided into two parts having equal sum.\n";
            
            // Reconstruct the first subset
            vector<int> subset1;
            findSubset(k, n - 1, arr, dp, subset1);
            
            // Reconstruct the second subset from the remaining elements
            vector<int> subset2;
            vector<bool> used(n, false);
            for (int num : subset1) {
                for (int i = 0; i < n; i++) {
                    if (arr[i] == num && !used[i]) {
                        used[i] = true;
                        break;
                    }
                }
            }
            
            // Fill the second subset with unused elements
            for (int i = 0; i < n; i++) {
                if (!used[i]) {
                    subset2.push_back(arr[i]);
                }
            }

            // Output the two subsets
            cout << "First Subarray: ";
            for(int num : subset1)
                cout << num << " ";
            cout << "\n";

            cout << "Second Subarray: ";
            for(int num : subset2)
                cout << num << " ";
            cout << "\n";
        }
        else
        {
            cout << "Array can't be divided into two parts of equal sum.";
        }
    }

    return 0;
}
