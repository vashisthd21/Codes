#include<stdio.h>
#define size 10
void reverse_array(int arr[]){
   for(int i=0,j=(size-1);i<j;i++,j--){
   int temp=arr[i];
   arr[i] = arr[j];
   arr[j] = temp;
   }
}
void new_printing_array(int arr[]){
    printf("Array after reversing : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void printArray(int arr[]){
    printf("Entered array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter value of arr[%d]:\n",i);
        scanf("%d",&arr[i]);
    }
    printArray(arr);
    reverse_array(arr);
    new_printing_array(arr);
}