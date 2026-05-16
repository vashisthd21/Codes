#include<iostream>
using namespace std ;
int main ()
{
    int n ;
    cout<<"Enter the value of n"<<endl;
    cin>>n ;
    int i = 1;
    int product = i*2;
    
    while (i<=n)
    {
        product = product*i ;
        i = i+1;

    }
    cout<<"Value of product is "<<product<<endl;

    /*int sum = 0;

    while (product>=n)
    {
        sum = sum + product;
        product = product + 1;

    }
    cout<<"Value of sum is "<<sum<<endl;*/
    //bakwas try 

    
}