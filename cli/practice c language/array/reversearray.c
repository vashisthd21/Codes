#include<stdio.h>
void reverse_array(int arr[],int size){
   for(int i=0,j=(size-1);i<j;i++,j--){
   int x=arr[i];
   arr[i] = arr[j];
   arr[j] = x;
   }
}
void old_printing_array(int arr[],int size){
    printf("This array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void new_printing_array(int arr[],int size){
    printf("New array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int size;
    int arr[100];
    printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    // printf("This array is : ");
    old_printing_array(arr,size);
    reverse_array(arr,size);
    new_printing_array(arr,size);
}