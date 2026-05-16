#include<iostream>
#include<bits/stdc++.h>
using namespace std;
// bool checkStatement(string statement){
//     if(statement == "x++" || statement == "++x"){
//         return true;
//     }
//     return false;
// }

int main(){
    int n;
    cin>>n;
    int x = 0;
    for(int i = 0;i<n;i++){
        string statement;
        cin>>statement;
        if(statement == "x++" || statement == "++x"){
        x++;
    }
        else{
            x--;
        }
    }
    cout<<x<<endl;

    return 0;

}