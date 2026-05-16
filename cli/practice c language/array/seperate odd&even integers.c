#include<stdio.h>
void printArray(int arr[],int elements){
    printf("Array is : ");
    for(int i=0;i<elements;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void even_array(int arr[],int elements){
    int even[20],j=0;
    int count=0;
    for(int i=0;i<elements;i++){
        if(arr[i]%2==0){
            count++;
        }
    }
    printf("No of even terms are : %d\n",count);
    for(int i=0;i<elements;i++){
        if(arr[i]%2==0){
            even[j]=arr[i];
            j++;
        }
    }
    printf("Even ");
    printArray(even,count);
}
void odd_array(int arr[],int elements){
    int odd[20],j=0;
    int count=0;
    for(int i=0;i<elements;i++){
        if(arr[i]%2==1){
            count++;
        }
    }
    printf("No of odd terms are : %d\n",count);
    for(int i=0;i<elements;i++){
        if(arr[i]%2==1||arr[i]%2==-1){
            odd[j]=arr[i];
            j++;
        }
    }
    printf("Odd ");
    printArray(odd,count);
}
int main(){
    int arr[20],elements;
    printf("Enter no. of elements u want to store ..\n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printArray(arr,elements);
    even_array(arr,elements);
    odd_array(arr,elements);
}