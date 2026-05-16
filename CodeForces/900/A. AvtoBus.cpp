#include <bits/stdc++.h>
using namespace std;

void solve(){
    long long n;
    cin>>n;
    if(n<4||n%2){
        cout<<-1<<endl;
        return;
    }
    long long x=(n+5)/6;
    long long y=n/4;
    if(x>y)cout<<-1<<endl;
    else cout<<x<<" "<<y<<endl;
}

int main(){
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    int t;
    cin>>t;
    while(t--)solve();
    return 0;
}
