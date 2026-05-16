#include<stdio.h>
int sum_of_right_diagonal(int arr[][10],int rows,int cols){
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
    if(rows==cols){
    printf("Sum of diagonal elements is : %d\n",sum_of_right_diagonal(arr,rows,cols));
    }
    else{
        printf("Given matrix is Not a Square Matrix \n");
        printf("So, Sum of diagonal elements is not applicable \n");
    }
}