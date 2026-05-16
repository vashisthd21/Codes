#include<iostream>
using namespace std;
int findIndex(string s,string sub){
    int ans = -1;
    for(int i = 0;i<s.length() - sub.length();i++){
        int j = 0;
        while(j < sub.length() && sub[j] == s[i+j]){
            j++;
        }
        if(j == sub.length()){
            return i;
        }
    }
    return -1;
}
int main(){
    string s,sub;
    cout<<"Enter the string : ";
    cin>>s;
    cout<<"Enter the substring : ";
    cin>>sub;
    int ans = findIndex(s,sub);
}