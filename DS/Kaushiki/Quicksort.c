#include<stdio.h>
void qsort(int arr[],int s,int e){
    int temp;
    if(s<e)
    {
        int pivot=arr[s];
        int i=s;
        int j=e+1;

        do{
            do
              i++;
              while(i<=e && arr[i]<pivot);

            do
              j--;
              while(arr[j]>pivot);

            if(i<j){
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }    
        } while(i<j);
        temp=arr[s];
        arr[s]=arr[j];
        arr[j]=temp;

        qsort(arr,s,j-1);
        qsort(arr,j+1,e);
    }
}
int main(){
     int i,n,arr[100];
    printf("Enter the size of array\n");
    scanf("%d",&n);
    printf("Enter the elments\n");
    for(i=0;i<n;i++){
          printf("Enter element %d ",i+1);
          scanf("%d",&arr[i]);
    }

    qsort(arr,0,n-1);
    printf("The sorted array is \n");
         for (i=0;i<n;i++)
         printf("%d ",arr[i]);  
}