// #include<stdio.h>
// int max_frequency_of_1(int arr[],int size){
//     int count=0,maxcount=0,length;
//     for (int i = 0; i <size ; i++) {
//         if(arr[i]==1){
//         count++;
//         length = count;
//         }
//         if(length>maxcount){
//             maxcount = length;
//         }
//         if(arr[i]==0){
//             count=0;
//         }
        
//     }
//     return maxcount;
// }
// int main(){
//     int size;
//     printf("Define size of array \n");
//     scanf("%d",&size);
//     int arr[size];
//     for(int i=0;i<size;i++){
//         printf("Enter the value of arr[%d]\n",i);
//         scanf("%d",&arr[i]);
//     }
//     printf("Maximum length is : %d",max_frequency_of_1(arr,size));
// }

#include<stdio.h>
void sum_of_rows(int arr[][10],int row,int colm){
    for(int i=0;i<row;i++){
        int sum_row =0;
        for(int j=0;j<colm;j++){
            sum_row += arr[i][j];
        }
        printf("Sum of row%d : %d\n",i+1,sum_row);
    }
}
int main(){
     int arr[10][10],rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    sum_of_rows(arr,rows,cols);
    return 0;
}

