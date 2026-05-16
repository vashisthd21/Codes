#include<stdio.h>
void sorting(int arr[],int elements){
    int temp,i,j;
    for(i=0;i<elements;i++){
        for(j=i+1;j<elements;j++){
            if(arr[i]>arr[j]){
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
    }
}
void input(int arr[],int n){
    for(int i=0;i<n;i++){
        printf("Arr[%d] = ",i);
        scanf("%d",&arr[i]);
    }
}
void print(int arr[],int n){
    printf("Array after sorting : ");
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
}
int main(){
    int n;
    printf("Enter size of array \n");
    scanf("%d",&n);
    int arr[n];
    input(arr,n);
    sorting(arr,n);
    print(arr,n);
    return 0;
}