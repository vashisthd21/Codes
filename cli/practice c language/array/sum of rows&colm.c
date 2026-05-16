// // PROBLEM 17
// #include<stdio.h>
// void sum_of_rows(int arr[][10],int row,int colm){
//     for(int i=0;i<row;i++){
//         int sum_row =0;
//         for(int j=0;j<colm;j++){
//             sum_row += arr[i][j];
//         }
//         printf("Sum of row%d : %d\n",i+1,sum_row);
//     }
// }
// void sum_of_colm(int arr[][10],int row,int colm){
//     for(int i=0;i<row;i++){
//         int sum_colm =0;
//         for(int j=0;j<colm;j++){
//             sum_colm += arr[j][i];
//         }
//         printf("Sum of column%d : %d\n",i+1,sum_colm);
//     }
// }
// int main(){
//      int arr[10][10],rows,cols;
//     printf("Enter no. of rows : \n");
//     scanf("%d",&rows);
//     printf("Enter no. of colm : \n");
//     scanf("%d",&cols);
//     for(int i=0;i<rows;i++){
//         for(int j=0;j<cols;j++){
//             printf("Enter value for arr[%d][%d]\n",i,j);
//             scanf("%d",&arr[i][j]);
//         }
//     }
//     sum_of_rows(arr,rows,cols);
//     sum_of_colm(arr,rows,cols);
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