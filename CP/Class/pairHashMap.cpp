#include<iostream> 
#include<vector>
#include <unordered_map> 
using namespace std;

vector<int> pairSum(int n,int x,vector<int> &arr)
{
    unordered_map<int,int> mpp; vector<int> ans;
    for(int i=0;i<n;i++)
    {
        int rem = x-arr[i];
        if(mpp.find(rem)!=mpp.end())
        {
            ans.push_back(mpp[rem]); ans.push_back(i);
            return ans;
        }
        mpp[arr[i]]=i;
    }
    ans.push_back(-1); return ans;
}
    
int main(){
    
    int n;
    cout<<"Enter size of array : "; 
    cin>>n;
    vector<int> arr(n,0);
    cout<<"Enter elements of array:"; 
    for(int i=0;i<n;i++)
    {
        cin >> arr[i];
    }
    int x;
    cout <<"Enter target value : "; 
    cin>>x;
    vector<int> ans = pairSum(n,x,arr); 
    if (ans.size() == 2) {
        cout << "Pair of indices: " << ans[0] << " " << ans[1] << endl;
    } else {
        cout << "No valid pair found!" << endl;
    }
}    