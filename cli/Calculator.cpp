#include<iostream>
using namespace std;
int main()
{
    int a,b;
    float c;

    char operation;

    cout<<"enter the first number 'a' for the calculation "<<endl;
    cin>>a;
    cout<<"\n"<<endl;
    cout<<"Enter the second number 'b' for the calculation "<<endl;
    cin>>b;
    cout<<"\n"<<endl;
    cout<<"Enter the desired operation which u want to perform between these two numbers "<<endl;
    cin>>operation;
    if (operation=='+')
    {
        c=a+b;
        cout<<"Answer for this operation is "<< c <<endl;
    }
    
    if (operation=='-')
    {
        c=a-b;
        cout<<"Answer for this operation is "<< c <<endl;
    }

    if (operation=='*')
    {
        c=a*b;
        cout<<"Answer for this operation is "<< c <<endl;
    }

    if (operation=='/')
    // In this operation we get only interger value ... its a error ....
    {
        c=a/b;
        cout<<"Answer for this operation is "<< c <<endl;
    }
    
// That's all from my side
}