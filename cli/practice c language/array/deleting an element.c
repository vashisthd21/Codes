#include<stdio.h>
void printArray_with_index(int arr[],int size){
    printf("Index\tElement\n");
    for(int i=0;i<size;i++){
        printf("%d\t%d\n",i,arr[i]);
    }
}
void deleting_element(int n,int arr[],int k){
    for(int i=k;i<n-1;i++){
       int temp=arr[i+1];
    arr[i+1]=arr[i];
    arr[i]=temp; 
    }
}
int main(){
    int n,k;
    printf("Enter size of array : ");
    scanf("%d",&n);
    int arr[n];
    for(int i=0;i<n;i++){
        printf(" arr[%d] = ",i);
        scanf("%d",&arr[i]);
    }
    printArray_with_index(arr,n);
    printf("Enter index of element u want to delete : ");
    scanf("%d",&k);
    deleting_element(n,arr,k);
    printArray_with_index(arr,n-1);
}
