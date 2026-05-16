#include<stdio.h>
int sum_of_odd_places(int arr[], int size){
    int sum =0;
    for(int i=0;i<size;i+=2){
     sum = sum + arr[i];
    }
    return sum; 
}
int sum_of_even_places(int arr[], int size){
    int sum =0;
    for(int i=1;i<size;i+=2){
     sum = sum + arr[i];
    }
   return sum;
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
    printf("Sum of values at odd places is : %d \n",sum_of_odd_places(arr,size));
    printf("Sum of values at even places is : %d \n",sum_of_even_places(arr,size));

}