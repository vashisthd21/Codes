#include<iostream>
using namespace std ;
int main(){
    int i =1;
    int product;
    int n ;
    cout<<"Enter the value of number for which u want to find factorial...\n"<<endl;
    cin>>n;
    while(i<=n)
    {
        product = product * i;
        i = i + 1 ;

    }
    cout<<"value of factorial of number n \n"<< product <<endl;

}