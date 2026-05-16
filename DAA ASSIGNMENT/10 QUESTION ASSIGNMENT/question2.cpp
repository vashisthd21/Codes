#include <bits/stdc++.h>
using namespace std;
using namespace std::chrono;

// QuickSort Algorithm
int partition(vector<int>& arr, int low, int high) {
    int pivot = arr[high];
    int i = low - 1;
    for (int j = low; j <= high - 1; j++) {
        if (arr[j] < pivot) {
            i++;
            swap(arr[i], arr[j]);
        }
    }
    swap(arr[i + 1], arr[high]);
    return (i + 1);
}

void quickSort(vector<int>& arr, int low, int high) {
    if (low < high) {
        int pi = partition(arr, low, high);
        quickSort(arr, low, pi - 1);
        quickSort(arr, pi + 1, high);
    }
}

// MergeSort Algorithm
void merge(vector<int>& arr, int left, int mid, int right) {
    int n1 = mid - left + 1;
    int n2 = right - mid;

    vector<int> L(n1), R(n2);
    for (int i = 0; i < n1; i++)
        L[i] = arr[left + i];
    for (int j = 0; j < n2; j++)
        R[j] = arr[mid + 1 + j];

    int i = 0, j = 0, k = left;
    while (i < n1 && j < n2) {
        if (L[i] <= R[j]) arr[k++] = L[i++];
        else arr[k++] = R[j++];
    }

    while (i < n1) arr[k++] = L[i++];
    while (j < n2) arr[k++] = R[j++];
}

void mergeSort(vector<int>& arr, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
}

// To Generate Random Array
vector<int> generateRandomArray(int size) {
    vector<int> arr(size);
    random_device rd;
    mt19937 gen(rd());
    uniform_int_distribution<> dis(1, 10000);
    for (int &x : arr) x = dis(gen);
    return arr;
}

// Function to Measure Time Complexity
void measureTimeComplexity() {
    vector<int> inputSizes = {1000, 5000, 10000, 20000, 50000, 100000};  // Different input sizes
   
    cout << "Input Size\tQuickSort Time (ms)\tMergeSort Time (ms)" << endl;

    for (int n : inputSizes) {
        vector<int> arr = generateRandomArray(n);

        // QuickSort Timing
        vector<int> quickSortArr = arr;
        auto start = high_resolution_clock::now();
        quickSort(quickSortArr, 0, n - 1);
        auto end = high_resolution_clock::now();
        auto quickSortTime = duration_cast<milliseconds>(end - start).count();

        // MergeSort Timing
        vector<int> mergeSortArr = arr;
        start = high_resolution_clock::now();
        mergeSort(mergeSortArr, 0, n - 1);
        end = high_resolution_clock::now();
        auto mergeSortTime = duration_cast<milliseconds>(end - start).count();

        cout << n << "\t\t" << quickSortTime << "\t\t\t" << mergeSortTime << endl;
    }
}

int main() {
    measureTimeComplexity();
    return 0;
}
