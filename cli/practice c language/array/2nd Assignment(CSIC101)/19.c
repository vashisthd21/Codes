#include <stdio.h>

int main() {
    int matrix[3][3];
    int i, j;

    printf("Enter the elements of the 3x3 matrix:\n");

    // Input for the 3x3 matrix
    for (i = 0; i < 3; i++) {
        for (j = 0; j < 3; j++) {
            scanf("%d", &matrix[i][j]);
        }
    }

    // Display the entered matrix
    printf("\nThe matrix you entered is:\n");
    for (i = 0; i < 3; i++) {
        for (j = 0; j < 3; j++) {
            printf("%d\t", matrix[i][j]);
        }
        printf("\n");
    }

    // Calculating the determinant
    int det = 0;
    for (i = 0; i < 3; i++) {
        det = det + (matrix[0][i] * (matrix[1][(i + 1) % 3] * matrix[2][(i + 2) % 3] - matrix[1][(i + 2) % 3] * matrix[2][(i + 1) % 3]));
    }

    printf("\nThe determinant of the 3x3 matrix is: %d\n", det);

    return 0;
}
