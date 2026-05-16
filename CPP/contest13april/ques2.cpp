#include<iostream>
using namespace std;
void solve(){
    int n,m,l,r;
    cin>>n>>m>>l>>r;
    int ans;
    ans = min(m,-l);
    cout<<-ans<<" "<<m-ans<<endl;
}
int main(){
    int t;
    cin>>t;
    while(t--){
        solve();

    }
    return 0;
}
#include <iostream>
using namespace std;

int main() {
    int t, n, m, l, r;
    cin >> t;
    while (t--) {
        cin >> n >> m >> l >> r;
        int k = min(m,-l);
        cout << -k << ' ' << m - k << '\n';
    }
    return 0;
}
