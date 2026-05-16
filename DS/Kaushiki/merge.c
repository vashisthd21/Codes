#include<stdio.h>
void Merge(int arr[50],int start,int mid,int end){
    int i,j,k,temp[50];
    i=start;j=mid+1;k=0;
    while(i<=mid && j<=end){

         if(arr[i]<=arr[j]){
            temp[k]=arr[i];
            i++;
            k++;
         }
         else{
            temp[k]=arr[j];
            j++;
            k++;
         }
    }

    while(i<=mid){
        temp[k]=arr[i];
        i++;
        k++;
    }
    while(j<=end){
        temp[k]=arr[j];
        j++;
        k++;
    }

    for(i=start;i<=end;i++){
         arr[i]=temp[i-start];
    }
}

void merge_sort(int arr[50],int start,int end){
    if(start < end){
        int mid=(start+end)/2;
        merge_sort(arr,start,mid);
        merge_sort(arr,mid+1,end);
        Merge(arr,start,mid,end);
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

    merge_sort(arr,0,n-1);
    printf("The sorted array is \n");
         for (i=0;i<n;i++)
         printf("%d ",arr[i]);     
}
