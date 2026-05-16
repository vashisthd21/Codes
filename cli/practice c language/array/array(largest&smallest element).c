#include<stdio.h>
void printing_array(int arr[],int size){
    printf("This array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int get_max(int arr[],int size){
    int i,max=arr[0];
    for(i=0;i<size;i++){
        if(arr[i]>max){
            max=arr[i];
        }
    }
    return max;
}
int get_min(int arr[],int size){
    int i,min=arr[0];
    for(i=0;i<size;i++){
        if(arr[i]<min){
            min=arr[i];
        }
    }
    return min;
}
int main(){
     int arr[100],size;
     printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printing_array(arr,size);
   printf("Largest element in the array is : %d \n",get_max(arr,size));
   printf("Smallest element in the array is : %d \n",get_min(arr,size));
}