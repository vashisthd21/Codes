#include<stdio.h>
void input(int* arr,int size){
    printf("Enter the values ----\n");
    for(int i=0;i<size;i++){
        printf("Array[%d] : ",i);
        scanf("%d",&arr[i]);
    }
}
void reverse(int* arr,int size){
    for(int i=0,j=size-1;i<j;i++,j--){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
void display(int* arr,int size){
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int array[100];
    // Alloting size of 100 to array
    int size;
    printf("Enter size of array : ");
    scanf("%d",&size);
    input(array,size);
    printf("Entered array is : ");
    display(array,size);

    reverse(array,size);

    printf("Reveresd array is : ");
    display(array,size);
}