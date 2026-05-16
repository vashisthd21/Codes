// PROBLEM 18
#include<stdio.h>
void lower_triangular(int arr[][10],int row,int colm){
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            if(i<j){
                arr[i][j]=0;
            }
        }
    }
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
    int arr[10][10],row,colm;
    printf("Enter no. of rows : \n");
    scanf("%d",&row);
    printf("Enter no. of colm : \n");
    scanf("%d",&colm);
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    print(arr,row,colm);
    lower_triangular(arr,row,colm);
    printf("Lower Triangular ");
    print(arr,row,colm);
}