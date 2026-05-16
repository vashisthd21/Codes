#include <iostream>
#include <vector>
using namespace std;

int findMajorityElement(vector<int>& nums) {
    int candidate = -1, count = 0;

    for (int num : nums) {
        if (count == 0) {
            candidate = num;
            count = 1;
        } else if (num == candidate) {
            count++;
        } else {
            count--;
        }
    }

    count = 0;
    for (int num : nums) {
        if (num == candidate) {
            count++;
        }
    }

    if (count > nums.size() / 2) {
        return candidate;
    } else {
        return -1; 
    }
}

int main() {
    vector<int> nums = {3, 1, 3, 3, 2};
    int majority = findMajorityElement(nums);
    if (majority != -1) {
        cout << "Majority Element: " << majority << endl;
    } else {
        cout << "No Majority Element" << endl;
    }
    return 0;
}