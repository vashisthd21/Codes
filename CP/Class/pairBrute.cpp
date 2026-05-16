#include<iostream> 
#include <vector>
using namespace std;
vector<int> pairSum(int n,int x,vector<int> &arr)
{
    vector<int> ans;
    for(int i=0;i<n;i++)
    {
        for(int j=i+1;j<n;j++){
            int sum = arr[i]+arr[j]; 
            if(sum==x) {
            ans.push_back(i); ans.push_back(j); 
            return ans;
            }
        }
    }
    ans.push_back(-1); 
    return ans;
}
int main(){
    
    int n;
    cout<<"Enter size of array : "; 
    cin>>n;
    vector<int> arr(n,0);
    cout<<"Enter elements of array : "; 
    for(int i=0;i<n;i++){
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
    