#include<stdio.h>
int main(){
    int size;
    int arr[100];
    printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    int sum_odd=0,sum_even=0;
    for(int i=0;i<size;i++){
        if(i%2==1)        //Because Index of array starts from 0 (i.e. 0 denotes odd place)
        {
            sum_even= sum_even +arr[i];
        }
        else if (i%2==0)
        {
            sum_odd = sum_odd +arr[i];
        }
        else 
        printf(" \n");
    }
     printf("Sum of values at odd places is : %d \n",sum_odd);
    printf("Sum of values at even places is : %d \n",sum_even);
}