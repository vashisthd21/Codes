#include<stdio.h>
void input(int arr[50],int n){
    printf("Enter the values \n");
    for(int i=0;i<n;i++){
        printf("arr[%d] : ",i);
        scanf("%d",&arr[i]);
    }
}
int max(int* arr,int size){
    int max = arr[0];
    for(int i =0;i<size;i++){
        if(arr[i]>max){
            max = arr[i];
        }
    }
    return max;
}
void sort(int* arr,int size,int exp){
    int new_arr[size];
    for(int i =0;i<size;i++){
        new_arr[i] = (arr[i] / exp)%10;
    }
    for(int i =0;i<size;i++){
        for(int j=i;j<size;j++){
            if(new_arr[i] > new_arr[j]){
                int temp = new_arr[i];
                new_arr[i] = new_arr[j];
                new_arr[j] = temp;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
}
void radix_sort(int* arr,int size){
    int max_val = max(arr,size);
    for(int exp = 1; (max_val / exp )> 0;exp *= 10){
        sort(arr,size,exp);
    }
}
void print(int arr[50],int n){
    printf("Array is : ");
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int arr[50],size;
    printf("Enter the size of array : ");
    scanf("%d",&size);
    input(arr,size);
    print(arr,size);
    radix_sort(arr,size);
    printf("Sorted ");
    print(arr,size);
}