#include <stdio.h>

void inputArray(int arr[], int n,char *name) {
    printf("Enter %d elements of array %s:\n", n, name);
    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }
}

void printPairsWithSum(int A[], int n, int B[], int m, int k) {
    int found = 0;

    printf("\nPairs (a, b) such that a + b = %d:\n", k);

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            if (A[i] + B[j] == k) {
                printf("(%d, %d)\n", A[i], B[j]);
                found = 1;
            }
        }
    }

    if (!found) {
        printf("No such pairs found.\n");
    }
}

int main() {
    int n, m, k;
    int A[100], B[100];

    printf("Enter size of array A: ");
    scanf("%d", &n);

    printf("Enter size of array B: ");
    scanf("%d", &m);

    inputArray(A, n, "A");
    inputArray(B, m, "B");

    printf("Enter value of k: ");
    scanf("%d", &k);

    printPairsWithSum(A, n, B, m, k);

    return 0;
}
