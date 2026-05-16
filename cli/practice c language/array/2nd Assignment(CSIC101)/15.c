#include<stdio.h>
void transposeArray(int rows,int cols1,int arr[][cols1]){
    printf("Transpose Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",arr[j][i]);
        }
        printf("\n");
    }
}
void printArray(int rows,int cols1,int arr[][cols1]){
    printf("Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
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
    transposeArray(rows,cols,arr);
}