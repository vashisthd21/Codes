#include<iostream>
#include<cmath>
using namespace std;

int x[100]; 
int n;

bool next_value(int k) {
    while(true) {
        x[k] = x[k] + 1;  
        if(x[k] > n) {
            x[k] = 0; 
            return false;
        }

        bool valid = true;
        for(int i = 1; i < k; i++) {
           
            if(x[i] == x[k] || abs(i - k) == abs(x[i] - x[k])) {
                valid = false;
                break;
            }
        }

        if(valid) return true;
    }
}

void general_backtracking(int k) {
    while(next_value(k)){
        i(k == n){
            for(int i = 1; i <= n; i++) {
                for(int j = 1; j <= n; j++) {
                    if(x[i] == j)
                        cout<<"Q ";
                    else
                        cout<<". ";
                }
                cout<<endl;
            }
            cout<<"------------------"<<endl;
        } 
        else{
            general_backtracking(k + 1);
        }
    }
}

int main() {
    cout<<"Enter number of queens: ";
    cin>>n;
    cout<<"All possible arrangements are:\n";
    cout<<"------------------"<<endl;
    for (int i = 1; i <= n; i++) {
        x[i] = 0;
    }

    general_backtracking(1);
    return 0;
}