#include<stdio.h>

void reverse_array(int arr[100],int size){
    for(int i=0,j=size-1;i<j;i++,j--){
        int val = arr[i];
        arr[i] = arr[j];
        arr[j] = val;
    }
}
void display_reverse(int arr[100],int size){
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int arr[100],num;
    
    printf("Enter no of elements you want to store in arr : ");
    scanf("%d",&num);
    //Taking input for array
    for(int i=0;i<num;i++){
        printf("arr[%d] : ",i);
        scanf("%d",&arr[i]);
    }
    printf("Entered : ");
    for(int i=0;i<num;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");

    reverse_array(arr,num);

    printf("Reveresd : ");
    display_reverse(arr,num);
}