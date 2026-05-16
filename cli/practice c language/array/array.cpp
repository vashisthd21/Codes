#include<iostream>
void ReverseArray(int arr[],int size){
    for(int i=0;i<size;i++){
        for(int j=size-1;j>i;j--){
            swap(arr[i],arr[j]);
        }
    }
}
void printArray(int arr[],int size){
    cout<<"Array is : ";
    for(int i=0;i<size;i++){
        cout<<arr[i] <<" ";
    }
}
using namespace std ;
int mainn(){
    int arr[100],size;
    cout<<"Enter the value of size of the array arr[]"<<endl;
    cin>>size;
    for(int i=0;i<size;i++){
        cout<<"Enter the value of arr[%d]"<< i <<endl;
    cin>>arr[i];
    } 
    // printingArray(arr,size);
    ReverseArray(arr,size);
    printArray(arr,size);
    return 0;
}