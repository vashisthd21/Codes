#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

void buildMaxHeap(vector<int> &heap) {
    make_heap(heap.begin() + 1, heap.end());
}

void mergeMaxPQ(vector<int> &A, int m, vector<int> &B, int n) {
    for (int i = 1; i <= n; ++i) {
        A[m + i] = B[i];
    }
    buildMaxHeap(A);
}

int main() {
    int m, n;

    cout << "Enter number of elements in A: ";
    cin >> m;
    vector<int> A(m + 1);
    cout << "Enter " << m << " elements for A (1-based index): ";
    for (int i = 1; i <= m; i++) {
        cin >> A[i];
    }

    buildMaxHeap(A);

    cout << "Enter number of elements in B: ";
    cin >> n;
    vector<int> B(n + 1);
    cout << "Enter " << n << " elements for B (1-based index): ";
    for (int i = 1; i <= n; i++) {
        cin >> B[i];
    }

    A.resize(m + n + 1);

    mergeMaxPQ(A, m, B, n);

    cout << "\nMerged Max Priority Queue (1-based):\n";
    for (int i = 1; i <= m + n; ++i) {
        cout << A[i] << " ";
    }
    cout << endl;

    return 0;
}
