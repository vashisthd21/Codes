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
int sum_of_right_diagonal(int rows,int cols,int arr[][cols]){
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
    if(rows==cols){
    printf("Sum of diagonal elements is : %d\n",sum_of_right_diagonal(rows,cols,arr));
    }
    else{
        printf("Given matrix is Not a Square Matrix \n");
        printf("So, Sum of diagonal elements is not applicable \n");
    }
}
