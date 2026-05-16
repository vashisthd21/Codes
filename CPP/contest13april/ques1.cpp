#include<iostream>
using namespace std;
int main(){
    int t;
    
    cin>>t;
    // string s1;
    // cin>>s1;
    // cout<<s1<<endl;
    while(t--){
        string s1;
        string s2;
        string s3;
        cin>>s1;
        cin>>s2;
        cin>>s3;
        string res = "";
        res += s1[0];
        res += s2[0];
        res += s3[0];
        // res += s[0];
        
        cout<<res<<endl;
    }
}