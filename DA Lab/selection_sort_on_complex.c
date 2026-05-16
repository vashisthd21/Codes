#include <stdio.h>
#include <math.h>

typedef struct {
    double real;
    double imag;
} Complex;

double magnitude(Complex c) {
    return sqrt(c.real * c.real + c.imag * c.imag);
}

int compare(Complex a, Complex b) {
    return magnitude(a) < magnitude(b);
}

void selectionSort(Complex arr[], int n) {
    for (int i = 0; i < n - 1; i++) {
        int min_idx = i;
        for (int j = i + 1; j < n; j++) {
            if (compare(arr[j], arr[min_idx])) {
                min_idx = j;
            }
        }
        Complex temp = arr[i];
        arr[i] = arr[min_idx];
        arr[min_idx] = temp;
    }
}
int main() {
    Complex arr[] = {{3, 4}, {1, 1}, {0, 6}, {2, 2}, {4, 3}};
    int n = sizeof(arr) / sizeof(arr[0]);

    selectionSort(arr, n);


    for (int i = 0; i < n; i++) {
        printf("(%.1f, %.1f) ", arr[i].real, arr[i].imag);
    }
    printf("\n");

    return 0;
}