#include<stdio.h>
void input(int matrix[10][10],int row,int col){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("Matrix[%d][%d] : ",i,j);
            scanf("%d",&matrix[i][j]);
        }
    }
}
void set_largest(int matrix[10][10],int row,int col){
    for(int i=0;i<row;i++){
        int max = matrix[i][0];
        for(int j=0;j<col;j++){
            if(matrix[i][j]>max){
                max = matrix[i][j];
            }
        }
        matrix[i][col]=max;
    }
}
void set_smallest(int matrix[10][10],int row,int col){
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
void display(int matrix[10][10],int row,int col){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("%d ",matrix[i][j]);
        }
        printf("\n");
    }
    printf("\n");
}
int main(){
    int matrix[10][10];
    int row,col;
    printf("Enter no. of rows : ");
    scanf("%d",&row);
    printf("Enter no. of columns : ");
    scanf("%d",&col);
    input(matrix,row,col);
    set_largest(matrix,row,col);
    set_smallest(matrix,row,col);
    matrix[row][col] = 0;          // Assigning last value to 0 
    int new_row = row+1;
    int new_col = col+1;
    printf("Original Matrix is : \n");
    display(matrix,row,col);
    printf("Matrix After change is : \n");
    display(matrix,new_row,new_col);
    return 0;
}