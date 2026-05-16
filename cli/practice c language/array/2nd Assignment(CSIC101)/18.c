// PROBLEM 18
#include<stdio.h>
void lower_triangular(int row,int colm,int arr[][colm]){
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            if(i<j){
                arr[i][j]=0;
            }
        }
    }
}
void printArray(int row,int colm,int arr[][colm]){
    printf("Matrix is : \n");
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
    int row,colm;
    printf("Enter no. of rows : \n");
    scanf("%d",&row);
    printf("Enter no. of colm : \n");
    scanf("%d",&colm);
    int arr[row][colm];
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printArray(row,colm,arr);
    lower_triangular(row,colm,arr);
    printf("Lower Triangular ");
    printArray(row,colm,arr);
}
