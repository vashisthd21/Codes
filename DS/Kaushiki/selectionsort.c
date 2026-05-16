#include<stdio.h>
#define max 100
int selection_sort(int arr[50],int n){
	int i;
    for( i=0;i<n;i++){
       int mini=i;
       int j=i+1;
       for(j=i+1;j<n;j++){
        if(arr[j]<arr[mini])
        mini=j;
       }
       int temp=arr[mini];
       arr[mini]=arr[i];
       arr[i]=temp;
    }
}