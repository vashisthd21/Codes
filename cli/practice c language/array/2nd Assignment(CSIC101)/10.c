#include<stdio.h>
void printArray(int rows,int cols1,int result[][cols1]){
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",result[i][j]);
        }
        printf("\n");
    }
}
void multiplication_of_matrix(int rows,int cols,int rows1,int cols1,int arr[][cols],int arr1[][cols1]){
    int result[rows][cols1],sum;
    if((cols != rows1)){
        printf("Multiplication is not possible ..\n");
    }
    else{
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols1;j++){
                result[i][j] = 0;
                for(int i=0;i<rows;i++){
                    for(int j=0;j<cols1;j++){
                        sum =0;
                        for(int k=0;k<cols;k++){
                            sum += (arr[i][k]*arr1[k][j]);
                            result[i][j]=sum;
                        }
                    }
                }
            }
        }
    }
    printArray(rows,cols1,result);
}
int main(){
    int rows,cols,rows1,cols1;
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
    printf("Enter no. of rows(for 2nd Array) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of colm(for 2nd Array) : \n");
    scanf("%d",&cols1);
    int arr1[rows1][cols1];
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    printf("Matrix 1 is \n");
    printArray(rows,cols,arr);
    printf("Matrix 2 is \n");
    printArray(rows,cols,arr1);
    printf("Multiplication Matrix is : \n");
    multiplication_of_matrix(rows,cols,rows1,cols1,arr,arr1);
}