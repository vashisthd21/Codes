#include<bits/stdc++.h>
using namespace std;

int main()
{
    vector<int>V={3,5,2,9};
    int n=V.size();
    int n1=2*n-1;
    int check=0;
    vector<int>ans;
    int mini=INT_MAX,maxi=INT_MIN;
    for(int i=0;i<n1-n;i++)
    {
        if(check)
        {
            mini=min(V[i],V[i+1]);
            ans.push_back(mini);
        }
        else
        {
            maxi=max(V[i],V[i+1]);
            ans.push_back(maxi);
        }
        check=!check;
        i+=2;  
    }
    reverse(ans.begin(),ans.end());
    for(auto i:V)
    {
        ans.push_back(i);
    }
    cout<<ans[0];
}