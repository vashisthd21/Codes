#include<stdio.h>
#define size 10
void input(int matrix[size][size],int row,int col){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("Matrix[%d][%d] : ",i,j);
            scanf("%d",&matrix[i][j]);
        }
    }
}
void set_value(int matrix[size][size],int row,int col){
    for(int i=0;i<row;i++){
        int max = matrix[i][0];
        for(int j=0;j<col;j++){
            if(matrix[i][j]>max){
                max = matrix[i][j];
            }
        }
        matrix[i][col]=max;
    }
    for(int i=0;i<col;i++){
        int min = matrix[0][i];
        for(int j=0;j<row;j++){
            if(matrix[j][i]<min){
                min = matrix[j][i];
            }
        }
        matrix[row][i]=min;
    }
}
int main(){
    int matrix[size][size];
    int row,col;
    printf("Enter no. of rows : ");
    scanf("%d",&row);
    printf("Enter no. of columns : ");
    scanf("%d",&col);
    input(matrix,row,col);
    set_value(matrix,row,col);
    matrix[row][col] = 0;          // Assigning last value to 0 

    printf("Original Matrix is : \n");
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("%d ",matrix[i][j]);
        }
        printf("\n");
    }
    printf("\n");
    printf("Matrix After change is : \n");
    for(int i=0;i<row +1 ;i++){
        for(int j=0;j<col+1;j++){
            printf("%d ",matrix[i][j]);
        }
        printf("\n");
    }
    printf("\n");
    return 0;
}