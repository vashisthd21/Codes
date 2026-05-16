#include <stdio.h>
void input(int matrix[10][10],int row,int col){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("Matrix[%d][%d] : ",i,j);
            scanf("%d",&matrix[i][j]);
        }
    }
}
void findSaddlePoint(int matrix[10][10],int row,int col) {
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < col; j++) {
            int element = matrix[i][j];
            int saddle_point = 1;  // 1 for true & 0 for false 

            for (int k = 0; k < col; k++) {
                if (element > matrix[i][k]) {
                    saddle_point = 0;
                    break;
                }
            }

            for (int k = 0; k < row; k++) {
                if (element < matrix[k][j]) {
                    saddle_point = 0;
                    break;
                }
            }

            if(saddle_point == 1){
                printf("Saddle Point found at (%d, %d): %d\n",i,j,element);
                return ;  
            }
        }
    }

    printf("No saddle point found in the matrix.\n");
}

int main() {
    int matrix[10][10];
    int row,col;
    printf("Enter no. of rows : ");
    scanf("%d",&row);
    printf("Enter no. of columns : ");
    scanf("%d",&col);
    input(matrix,row,col);
    
    findSaddlePoint(matrix,row,col);

    return 0;
}
