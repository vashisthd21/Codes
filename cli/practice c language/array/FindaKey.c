// Linear search in a array to find a key 
#include<stdio.h>
void find_key(int arr[],int size){
    int key;
    int flag =0;
    printf("Enter key you want to search in array \n");
    scanf("%d",&key);
   for(int i=0;i<size;i++){
    if(arr[i]==key){
        flag =1;
        printf("Key is present at %d index \n",i);
        }
   }
   if(flag==0){
    printf("Key is absent \n");
   }
}
int main(){
    int arr[100],size;
    printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
find_key(arr,size);
}