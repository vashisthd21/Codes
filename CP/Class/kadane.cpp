#include<iostream>
#include<climits>
#include<vector>
using namespace std;

vector<int> findMaxSumSubarray(vector<int>& nums)
{
    int n = nums.size();
    int maxSum = INT_MIN;
    int subarrayStart = 0, subarrayEnd = 0, tempStart = 0;
    int currentSum = 0;

    for(int i = 0; i < n; i++)
    {
        currentSum += nums[i];

        if(currentSum > maxSum)
        {
            maxSum = currentSum;
            subarrayStart = tempStart;
            subarrayEnd = i;
        }

        if(currentSum < 0)
        {
            currentSum = 0;
            tempStart = i + 1;
        }
    }

    while (subarrayStart <= subarrayEnd && nums[subarrayStart] == 0) {
        subarrayStart++;
    }
    
    cout << "Maximum sum of the subarray is: " << maxSum << endl;

    vector<int> result;
    for(int i = subarrayStart; i <= subarrayEnd; i++)
    {
        result.push_back(nums[i]);
    }

    return result;
}

int main()
{
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    vector<int> nums(n);
    cout << "Enter elements of array:" << endl;
    for(int i = 0; i < n; i++)
    {
        cout << "Enter nums[" << i << "]: ";
        cin >> nums[i];
    }

    vector<int> result = findMaxSumSubarray(nums);

    cout << "Subarray with maximum sum is: ";
    for(int num : result)
    {
        cout << num << " ";
    }

    return 0;
}
