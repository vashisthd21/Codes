#include <iostream>
#include <vector>
#include <unordered_set>
#include <cmath>
using namespace std;

class Solution {
public:
    int uniqueXorTriplets(vector<int>& nums) {
        int n = nums.size();

        // if (n == 1) return 1;  // Only one element, only one possible XOR value
        // if (n == 2) return 2;  // Two elements, only two possible XOR values: nums[0] ^ nums[0], nums[1] ^ nums[1]

        // Step 1: Find the highest bit in the number 'n'.
        int highestBit = 0;
        while ((1 << (highestBit + 1)) <= n) {
            highestBit++;
        }

        // Step 2: Now calculate the possible distinct XOR results based on highest bit.
        // The number of distinct XOR results is not always equal to 2^(highestBit + 1).
        int result = 1 << (highestBit + 1);  // Start by calculating 2^(highestBit + 1)

        // If `n` is a perfect power of two, subtract 1 to avoid counting an extra XOR result
        // For example: if n = 4, the distinct XOR results are {1, 2, 3, 4}, so we subtract 1.
        if ((n & (n - 1)) == 0) {
            result--;
        }

        return result;
    }
};

int main() {
    Solution sol;
    vector<int> nums = {3,1,2,4};  // Example input
    cout << "Number of unique XOR triplet values: " << sol.uniqueXorTriplets(nums) << endl;
    return 0;
}
