#include<iostream>
using namespace std ;
int main ()
{
    int n ;
    cout<<"Enter the value of n "<<endl;
    cin>>n;
    int row = 1 ;
    while (row<=n )
    {
        //space print karna h ab 
        int space = n - row ;
        while (space)
        {
            cout<<" ";
            space = space - 1;

        }

        // ab stars print kralo
        int col = 1;
        while (col<=row )
        {
            cout<<"* ";
            col = col+1;

        }
        cout<<endl;
        row = row +1;
        
    }
}