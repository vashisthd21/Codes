#include <bits/stdc++.h>
using namespace std;

int solve() {
    string s;
    cin>>s;
    int count0 = 0;
    int count1 = 0;
    for(char c : s){
        if(c == '0'){
            count0++;
        }
        else{
            count1++;
        }
    }
    if(count0 == count1)return 0;
    
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(NULL);

    int t;
    cin >> t;
    while (t--) {
        cout << solve() << endl;
    }
    return 0;
}