#include <stdio.h>

#define MAX_TERMS 100


typedef struct Term {
    int row;
    int col;
    int value;
}Term;
void input(Term matrix[50],int size){
    for(int i=0;i<size;i++){
        printf("Enter row no. of element : ");
        scanf("%d",&matrix[i].row);
        printf("Enter column no. of element : ");
        scanf("%d",&matrix[i].col);
        printf("Enter value of element : ");
        scanf("%d",&matrix[i].value);
    }
}
// Function to add two sparse matrices
void addSparseMatrices(struct Term matrix1[], int size1, struct Term matrix2[], int size2) {
    struct Term result[MAX_TERMS];
    int i, j, k;
    i = j = k = 0;

    while (i < size1 && j < size2) {
        
        if (matrix1[i].row < matrix2[j].row || (matrix1[i].row == matrix2[j].row && matrix1[i].col < matrix2[j].col)) {
            result[k] = matrix1[i];
            k++;i++;
        } 
        else if (matrix1[i].row > matrix2[j].row || (matrix1[i].row == matrix2[j].row && matrix1[i].col > matrix2[j].col)) {
            result[k] = matrix2[j];
            k++;j++;
        } 
        else {
            
            result[k].row = matrix1[i].row;
            result[k].col = matrix1[i].col;
            result[k].value = matrix1[i].value + matrix2[j].value;
            k++;
            i++;
            j++;
        }
    }

    // Copy the remaining terms
    while (i < size1) {
        result[k] = matrix1[i];
        k++;i++;
    }

    while (j < size2) {
        result[k] = matrix2[j];
        k++;j++;
    }

    
    printf("Resultant Sparse Matrix:\n");
    for (int x = 0; x < k; ++x) {
        printf("%d %d %d\n", result[x].row, result[x].col, result[x].value);
    }
}

int main() {
    
    struct Term matrix1[50],matrix2[50];
    int size1,size2;
    printf("Enter no of terms in matrix 1 : ");
    scanf("%d",&size1);
    printf("Enter no of terms in matrix 2 : ");
    scanf("%d",&size2);
    printf("input for matrix 1 \n");
    input(matrix1,size1);
    printf("input for matrix 1 \n");
    input(matrix2,size2);

    addSparseMatrices(matrix1, size1, matrix2, size2);

    return 0;
}
