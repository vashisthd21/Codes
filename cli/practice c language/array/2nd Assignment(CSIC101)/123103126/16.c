#include<stdio.h>
int sum_of_diagonal(int arr[][10],int rows,int cols){
    int sum =0;
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            if(i==j){
                sum+= arr[i][j];
            }
        }
    }
    return sum;
}
void print(int arr[][10],int row,int colm){
    printf("Matrix is : \n");
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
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
    print(arr,rows,cols);
    if(rows==cols){
    printf("Sum of diagonal elements is : %d\n",sum_of_diagonal(arr,rows,cols));
    }
    else{
        printf("Given matrix is Not a Square Matrix \n");
        printf("So, Sum of diagonal elements is not applicable \n");
    }
}
