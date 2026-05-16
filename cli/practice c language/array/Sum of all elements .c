#include<stdio.h>
int sum(int arr[],int n){
    int sum=0;
    for(int i=0;i<n;i++){
        sum+=arr[i];
    }
    return sum;
}
void input(int arr[],int n){
    for(int i=0;i<n;i++){
        printf("Arr[%d] = ",i);
        scanf("%d",&arr[i]);
    }
}
int main(){
    int n;
    printf("Enter size of array \n");
    scanf("%d",&n);
    int arr[n];
    input(arr,n);
    printf("Sum of all elements is : %d\n",sum(arr,n));
    return 0;
}