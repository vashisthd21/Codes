#include<iostream>
using namespace std;
int main(){
    int i;
    cout<<"Enter the vaule of i "<<endl;
    cin>>i;
    int *p=&i;
    int n;
    cout<<"Enter the number u want to add in the integer i "<<endl;
    cin>>n;
    for(int j=1;j<=n;j++){
    (*p)++;}
    cout<<"Required value is : "<<*p;
}