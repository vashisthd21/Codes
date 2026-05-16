#include <bits/stdc++.h>
using namespace std;

void solve() {
    string s;
    cin>>s;
    int count0 = 0,count1 = 0;
    for(char c:s){
        if(c == '0')count0++;
        else{
            count1++;
        }
    }
    int pair = min(count0,count1);
    if(pair%2 == 0){
        cout<<"NET"<<endl;
        return ;
    }
    cout<<"DA"<<endl;
    return ;
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(NULL);

    int t;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}