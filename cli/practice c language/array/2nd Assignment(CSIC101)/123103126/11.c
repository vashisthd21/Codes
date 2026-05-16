    #include<stdio.h>
    #include<stdbool.h>
    void print(int row,int col,int arr[][col]){
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");}
    }
    bool isIdentityMatrix(int row,int col,int arr[][col]) {
    
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if ((i == j && arr[i][j] != 1) || (i != j && arr[i][j] != 0)) {
                    return 0;
                }
            }
        }

        return 1;
    }

    int main() {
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
        printf("Matrix is \n");
        print(rows,cols,arr);
    if(isIdentityMatrix(rows,cols,arr)){
    printf("Matrix is an Identity Matrix\n");
    }
    else{
        printf("Matrix is not an Identity Matrix\n");
    }
        return 0;
    }