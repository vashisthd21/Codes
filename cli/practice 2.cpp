#include<iostream>
using namespace std ;
int main ()
{
    int n ;
    cout<< "Enter the value of n "<<endl;
    cin>> n ;
    int i = 1;
    int product = 1;

    while(i<=n)
    {
        product = product*i;


        i = i +1;

    }

    cout<< "Value of product "<<product<<endl;


}