#include<stdio.h>
#define max 100
typedef struct sparse
{
    int row,col,val;
}spterm;
void input(spterm matrix[]){
    printf("Enter the no. of rows of matrix : ");
    scanf("%d",&matrix[0].row);
    printf("Enter the no. of columns of matrix : ");
    scanf("%d",&matrix[0].col);
    printf("Enter the no. of non-zero values of matrix : ");
    scanf("%d",&matrix[0].val);
    for(int i=1;i<=matrix[0].val;i++){
        printf("Enter row no. of element : ");
        scanf("%d",&matrix[i].row);
        printf("Enter column no. of element : ");
        scanf("%d",&matrix[i].col);
        printf("Enter non-zero element : ");
        scanf("%d",&matrix[i].val);
    }
}
void display(spterm sparse[]){
    int k=1;
    for(int i=0;i<sparse[0].row;i++)
    {
        for(int j=0;j<sparse[0].col;j++)
        {
            if(sparse[k].row == i)
            {
                if(sparse[k].col == j){
                    printf("%d\t",sparse[k].val);
                    k++;
                }
                else{
                printf("0\t");
            }
            }
            else
            {
                printf("0\t");
            }
        }
        printf("\n");
    }
}
void addSparse(spterm matrix1[], int size1, spterm matrix2[], int size2) {
    spterm result[2*max];
    int i, j, k;
    i = j = k = 1;
    result[0].row = matrix1[0].row;
    result[0].col = matrix1[0].col;
    while (i <= size1 && j <= size2) {
        if (matrix1[i].row < matrix2[j].row || (matrix1[i].row == matrix2[j].row && matrix1[i].col < matrix2[j].col)) {
            result[k++] = matrix1[i++];    } 
        else if (matrix1[i].row > matrix2[j].row || (matrix1[i].row == matrix2[j].row && matrix1[i].col > matrix2[j].col)) {
            result[k++] = matrix2[j++];    } 
        else {
            result[k].row = matrix1[i].row;
            result[k].col = matrix1[i].col;
            result[k].val = matrix1[i].val + matrix2[j].val;
            k++;
            i++;
            j++;
        }
    }

    
    while (i <= size1) {
        result[k++] = matrix1[i++];
    }

    while (j <= size2) {
        result[k++] = matrix2[j++];
    }
    display(result);
}
int main(){
    spterm matrix1[max],matrix2[max];
    printf("Taking inputs for Matrix 1 -------\n");
    input(matrix1);
    printf("Taking inputs for Matrix 2 -------\n");
    input(matrix2);
    int size1 = matrix1[0].val;
    int size2 = matrix2[0].val;
    addSparse(matrix1,size1,matrix2,size2);
}