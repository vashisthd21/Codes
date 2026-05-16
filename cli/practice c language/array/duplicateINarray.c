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
void duplicateInArray(int arr[], int size){
    int c[size];
    int d=0;
    for(int i=0;i<size;i++){
        for(int j=i+1;j<size;j++){
        if(arr[i]==arr[j]){
            c[d++]=arr[j];
            
        }
        break;
        }
    }
    printf("Total number of duplicate elements found in the array is : %d\n",d);
    printf("Duplicate elements : ");
    for(int i=0;i<d;i++)
    printf("%d  ",c[i]);
}
int main(){
    int size;
    printf("Enter the size of array \n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    sorting(arr,size);
    duplicateInArray(arr,size);
}