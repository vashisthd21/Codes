// we can use it for numbers upto 32 or 33

#include<iostream>
using namespace std;
int main (){
    int i = 1 ;
    int product = i ;
    int n ;
    cout<<"Enter the ending value 'n' \n"<<endl;
    cin>>n;
    cout<<"Enter the starting value 'i' \n"<<endl;
    cin>>i;
    while (i<=n){
        product = product * i;
        i = i + 1;

    }
    cout<<"Value of the product of numbers starting from i upto n is equal to :- "<< product <<endl;


}