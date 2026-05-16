#include<stdio.h>
void pattern(int x){
    for(int i=0;i<x;i++){
        printf("*");
    }
    printf("\n");
}
int main(){
    int size;
    printf("Enter size of array :\n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter value of arr[%d]:\n",i);
        scanf("%d",&arr[i]);
    }
    printf("Element\t\tValue\tHistogram \n");
    for(int i=0;i<size;i++){
        printf("%d\t%d\t",i,arr[i]);
        pattern(arr[i]);
    }
}