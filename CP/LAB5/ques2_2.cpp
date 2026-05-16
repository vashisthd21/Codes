#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
void maxHeapify(std::vector<int>& A, int i, int size) {
    int largest = i;
    int left = 2 * i + 1;
    int right = 2 * i + 2;
    if (right < size && A[right] >= A[largest])
        largest = right;
    if (left < size && A[left] >= A[largest])
        largest = left;
    if (largest != i) {
        swap(A[i], A[largest]);
        maxHeapify(A, largest, size);
    }
}

void buildMaxHeap(std::vector<int>& A, int size) {
    for (int i = size / 2 - 1; i >= 0; --i)
        maxHeapify(A, i, size);
}

void mergeMaxPQs(std::vector<int>& A, int m, std::vector<int>& B, int n) {
    for (int i = 0; i < n; ++i)
        A[m + i] = B[i];
    buildMaxHeap(A, m + n);
}

vector<int> inputMaxPQ(int size, const std::string& name) {
    vector<int> pq(size);
    cout << "Enter " << size << " elements for max-PQ " << name << " (ensure max-heap property):\n";
    for (int i = 0; i < size; ++i) {
        cout << "Element " << i + 1 << ": ";
        cin >> pq[i];
    }
    return pq;
}

int main() {
    int m, n;
    cout<< "Enter the number of elements in max-PQ A (m): ";
    cin>> m;
    cout<< "Enter the number of elements in max-PQ B (n): ";
    cin>> n;
    vector<int> A = inputMaxPQ(m, "A");
    vector<int> B = inputMaxPQ(n, "B");
    A.resize(m + n);
    mergeMaxPQs(A, m, B, n);
    cout<< "\nMerged Max-PQ A: ";
    for (int x : A)
        std::cout << x << " ";
    cout<<endl;
    return 0;
}