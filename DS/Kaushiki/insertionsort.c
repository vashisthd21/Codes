#include<stdio.h>
#define max 100
int insertion_sort(int arr[],int n){
	int i;
    for( i=1;i<n;i++){
       int num=arr[i];
       int j=i-1;
       for(j=i-1;j>=0;j--){
        if(arr[j]>num)
            arr[j+1]=arr[j];
        else 
            break;
       }
       arr[j+1]=num;
    }
}
int main(){
    int arr[max],i=0,n;
    printf("Enter the number of elements in the array:  \n");
    scanf("%d",&n);
    for(i=0;i<n;i++){
    printf("Enter elemnts of the array \n");
    printf("enter elemnt %d ",i+1);
    scanf("%d",&arr[i]);
    }
   // int sorted_arr = selection_sort(arr[i],n);
    
    insertion_sort(arr,n);
    
    printf("the sorted array is: ");
    for(i=0;i<n;i++){
	printf("%d  ",arr[i]);
}
}
//sorted data with duplicaye elements
//reverse sorted data means decending
//reverse sorted with duplicates
//mixed sorted data