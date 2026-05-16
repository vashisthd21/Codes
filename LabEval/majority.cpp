#include <iostream>
#include <vector>
using namespace std;

int majorityElement(vector<int>& nums) {
    int candidate = -1, count = 0;

    for (int num : nums) {
        if (count == 0) {
            candidate = num;
            count = 1;
        } 
        else if (num == candidate) {
            count++;
        } 
        else {
            count--;
        }
    }

    count = 0;
    for (int num : nums) {
        if (num == candidate) {
            count++;
        }
    }

    if (count > nums.size() / 2)
        return candidate;
    
    return -1; 
}

int main() {
    vector<int> nums;
    int n;
    cin>>n;
    for(int i = 0;i<n;i++){
        int num;
        cin>>num;
        nums.push_back(num);
    }
    int majority = majorityElement(nums);
    cout<<majority<<endl;
    return 0;
}