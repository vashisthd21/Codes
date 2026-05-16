#include<iostream>
using namespace std;
int main(){
    int input;
    cin>> input;
    int i = 0;
    while(input > 0){
        input -= (i*i + i)/2;
        if(input >= 0){
            i++;
        }
        
    }
    cout<< i-1 << endl;
    return 0;
}