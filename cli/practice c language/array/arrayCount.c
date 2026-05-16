#include<stdio.h>
void printing_array(int arr[],int size){
    printf("This array is : ");
    for(int i=0;i<size;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
// int postive_values(int arr[],int size){
//     int c=0;
//     for(int i=0;i<size;i++){
//         if(arr[i]>0){
//             c++;
//         }
//     }
//     return c; 
// }
// int even_values(int arr[],int size){
//     int c=0;
//     for(int i=0;i<size;i++){
//         if(arr[i]%2==0){
//             c++;
//         }
//     }
//     return c; 
// }
// int odd_values(int arr[],int size){
//     int c=0;
//     for(int i=0;i<size;i++){
//         if(arr[i]%2==1||arr[i]%2==-1){
//             c++;
//         }
//     }
//     return c; 
// }

int main(){
     int arr[100],size;
     printf("Enter the size of array \n");
    scanf("%d",&size);
    for(int i=0;i<size;i++){
        printf("Enter the value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printing_array(arr,size);
//    printf("Number of +ve value in array is : %d\n",postive_values(arr,size));
//     printf("Number of even value in array is : %d\n",even_values(arr,size));
//     printf("Number of odd value in array is : %d\n",odd_values(arr,size));
}