#include<iostream>
#include <vector>
using namespace std;
bool check(vector<int>& nums) {
        vector<int> arr = nums;
        // sort(nums.begin(),nums.end());
        int index = 0;
        for(int i = 0 ;i<nums.size();i++){
            if(arr[i] > arr[i+1]){
                index = i+1;
                break;
            }
        }
        cout<<"Index is "<<index<<endl;
        // for(int i = 0;i<nums.size();i++){
        //     if(nums[i] != arr[(index++)%nums.size()]){
        //         return false;
        //     }
        //     else{
        //         continue;
        //     }
        // }
        return true;
    }
int main(){
    vector<int> nums;
    nums.push_back(1);
    nums.push_back(2);
    nums.push_back(3);
    nums.push_back(4);
    nums.push_back(5);

    cout<<check(nums);
}