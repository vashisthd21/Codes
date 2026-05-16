// PROBLEM 17
#include<stdio.h>
void printArray(int rows,int cols1,int arr[][cols1]){
    printf("Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
void sum_of_rows(int row,int colm,int arr[][colm]){
    for(int i=0;i<row;i++){
        int sum_row =0;
        for(int j=0;j<colm;j++){
            sum_row += arr[i][j];
        }
        printf("Sum of row%d : %d\n",i+1,sum_row);
    }
}
void sum_of_colm(int row,int colm,int arr[][colm]){
    for(int i=0;i<row;i++){
        int sum_colm =0;
        for(int j=0;j<colm;j++){
            sum_colm += arr[j][i];
        }
        printf("Sum of column%d : %d\n",i+1,sum_colm);
    }
}
int main(){
     int rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    int arr[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printArray(rows,cols,arr);
    sum_of_rows(rows,cols,arr);
    sum_of_colm(rows,cols,arr);
}
