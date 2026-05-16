#include<bits/stdc++.h>
using namespace std;
int main(){
    int oneX,oneY;
    for(int i = 1;i<=5;i++){
        for(int j = 1;j<=5;j++){
            int num;
            cin>>num;
            if(num == 1){
                oneX= i;
                oneY = j;
            }
        }
    }
    int result = abs(oneX - 3) + abs(oneY -3);
    cout<<result;
    return 0;
}