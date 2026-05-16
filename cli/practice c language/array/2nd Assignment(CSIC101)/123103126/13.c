#include<stdio.h>
void new_printing_array(int arr[],int size){
    printf("New array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void new_sorted_array(int arr[],int size){
    printf("New array is after sorting in assending order : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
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
int main(){
    int n,k;
    printf("Enter value of size of array :\n");
    scanf("%d",&n);
    int arr[20];
    for(int i=0;i<n;i++){
        printf(" arr[%d] = ",i);
        scanf("%d",&arr[i]);
    }
    printf("How many elements u want to enter in array : ");
    scanf("%d",&k);
    int new_size=(n+k);
    for(int i=n;i<new_size;i++){
        printf(" arr[%d] = ",i);
        scanf("%d",&arr[i]);
    }
    new_printing_array(arr,new_size);
    sorting(arr,new_size);
    new_sorted_array(arr,new_size);
}
