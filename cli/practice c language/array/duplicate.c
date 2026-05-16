#include<stdio.h>
void count_duplicate(int arr[],int size){
    int count =0;
    for(int i=1;i<size;i++)
    {
        if(arr[i]==arr[i-1])
        {
            count++;
            while(arr[i]==arr[i-1]) i++;
        }
    }
    printf("Total number of duplicate elements found in the array is : %d\n",count);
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
int main()
{
    int size;
    printf("Enter the size of array : ");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++)
    {   printf("Value of arr[%d] : ",i);
        scanf("%d",&arr[i]);
    }
    sorting(arr,size);
    count_duplicate(arr,size);
    return 0;
}
