#include<stdio.h>
void printArray(int rows,int cols,int add[][cols]){
    printf("Addition Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",add[i][j]);
        }
        printf("\n");
    }
}
void add_array(int rows,int cols,int rows1,int cols1,int arr[][cols],int arr1[][cols1]){
     int add[rows][cols];
     if(rows==rows1 && cols==cols1){
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                add[i][j]=arr[i][j] + arr1[i][j];
            }
        }
    }
    printArray(rows,cols,add);
}
int main(){
    int rows,cols,rows1,cols1;
    printf("Enter no. of rows(for 1st Array): \n");
    scanf("%d",&rows);
    printf("Enter no. of column(for 1st Array): \n");
    scanf("%d",&cols);
    int arr[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Enter no. of rows(for 2nd Array) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of column(for 2nd Array) : \n");
    scanf("%d",&cols1);
    int arr1[rows1][cols1];
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    add_array(rows,cols,rows1,cols1,arr,arr1);
}
