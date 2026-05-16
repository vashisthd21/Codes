  #include<stdio.h>
  void printing_array(int arr[],int size){
      printf("This array is : ");
      for(int i=0;i<size;i++){
          printf("%d ",arr[i]);
      }
      printf("\n");
  }
  int sum_of_alternate_number_in_array(int arr[], int size){
        int c=0;
        if (size%2==0){
        for(int j=0;j<size;j+=2)
      {
          arr[c]=arr[j]+arr[j+1];
          printf("Sum of arr[%d] + arr[%d] : %d \n",j,j+1,arr[c]);
      }
        }
        else if(size%2!=0){
          int j;
          for(j=0;j<(size-1);j+=2)
      {
          arr[c]=arr[j]+arr[j+1];
          printf("Sum of arr[%d] + arr[%d] : %d \n",j,j+1,arr[c]);
      }
        if(j=(size-1)){
      arr[c]=2*arr[j];
      printf("Sum of last array(2*arr[%d]) : %d \n",size,arr[c]);
      }
        }
        else
        printf("Input is not sufficient \n");
  return 0;
  }
  int main(){
      int size;
      int arr[100];
      printf("Enter the size of array \n");
      scanf("%d",&size);
      for(int i=0;i<size;i++){
          printf("Enter the value of arr[%d]\n",i);
          scanf("%d",&arr[i]);
      }
      printing_array(arr,size);
    sum_of_alternate_number_in_array(arr,size);
  }