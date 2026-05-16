#include<stdio.h>
void reverse_array(int arr[],int size){
   for(int i=0,j=(size-1);i<j;i++,j--){
   int temp=arr[i];
   arr[i] = arr[j];
   arr[j] = temp;
   }
}
void copy_array(int arr[],int arr1[],int size){
    for(int i=0;i<size;i++){
        arr1[i]=arr[i];
    }
}
void new_printing_array(int arr[],int size){
    printf("New array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void printArray(int arr[],int size){
    printf("Entered array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int size;
    printf("Enter size of array :\n");
    scanf("%d",&size);
    int arr[size];
    int arr1[size];
    for(int i=0;i<size;i++){
        printf("Enter value of arr[%d]:\n",i);
        scanf("%d",&arr[i]);
    }
    printArray(arr,size);
    reverse_array(arr,size);
    copy_array(arr,arr1,size);
    new_printing_array(arr1,size);
}