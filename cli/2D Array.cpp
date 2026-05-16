#include<iostream>
using namespace std;
void searchKey(int arr[][3],int size1,int size2){
    int i,j,key;
    bool flag=0;
   cout<<"Enter the key u want to search in array "<<endl;
   cin>>key;
   for(i=0;i<size1;i++){
    for(j=0;j<size2;j++){
        if(key==arr[i][j]){
            flag=1;
            cout<<"key is present at arr["<<i<<"]"<<"["<<j<<"]"<<endl;
        }
    }
   }
   if(flag==0){
    cout<<"key is absent in this array "<<endl;
   }
}
void row_wise_sum(int arr[][3],int size1,int size2){
    int i,j;
    for(i=0;i<size1;i++){
        int sum=0;
        for(j=0;j<size2;j++){
            sum = sum + arr[i][j];
        }
        cout<<"Sum of row "<<i<<" is : "<<sum<<endl;
        
    }
}
void print_in_waveform(int arr[][3],int size1,int size2){
    int i,j;
    for(j=0;j<size2;j++){
        if(j%2==0){
            for(i=0;i<size1;i++){
                cout<<arr[i][j]<<" ";
            }
        }
        else if(j%2==1){
            for(i=(size1-1);i>=0;i--){
               cout<<arr[i][j]<<" "; 
            }
        }
        else 
        cout<<" ";
    }
}
int main(){
    int arr[100][3];
    int size1,size2;
    cout<<"Enter row size "<<endl;
    cin>>size1;
    cout<<"Enter column size "<<endl;
    cin>>size2;
    for(int i=0;i<size1;i++){
        for(int j=0;j<size2;j++){
            cout<<"Enter value for arr["<<i<<"]"<<"["<<j<<"]"<<endl;
            cin>>arr[i][j];
        }
    }
    // printing array 
    cout<<"array is : "<<endl;
    for(int i=0;i<size1;i++){
        for(int j=0;j<size2;j++){
    cout<<arr[i][j]<<" ";
    }
    cout<<endl;
    }
    searchKey(arr,size1,size2);
    row_wise_sum(arr,size1,size2);
    print_in_waveform(arr,size1,size2);
} 