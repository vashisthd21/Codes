#include<stdio.h>
void unique_elements(int arr[],int size)
{
    for(int i=0;i<size;i++){
    int c[100];
    int d=0,flag=0;
        for(int j=i+1;j<size;j++){
        if(arr[i]==arr[j]){
            c[d++]=arr[j];
        }
        }
        for(int j=0;j<size;j++){
            if(arr[i]==c[j])
            flag=1;
        }
           
        if(flag==0){
            printf("%d ",arr[i]);
        } 
}
}

int main(){
    int size;
    printf("Enter the size of array \n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++)
    {
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printf("The unique elements found in the array is : ");
    unique_elements(arr,size);
}
