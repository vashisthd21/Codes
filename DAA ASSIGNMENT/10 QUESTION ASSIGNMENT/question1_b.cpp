#include<bits/stdc++.h>

using namespace std;

// Insertion Sort
void insertionSort(vector<int>& arr) {
    int comparisons = 0, swaps = 0;
    for (int i = 1; i < arr.size(); i++) {
        int key = arr[i];
        int j = i - 1;
        while (j >= 0 && arr[j] > key) {
            comparisons++;
            arr[j + 1] = arr[j];
            j--;
            swaps++;
        }
        arr[j + 1] = key;
        comparisons++;
    }
    cout << "Insertion Sort Comparisons: " << comparisons << " Swaps: " << swaps << endl;
}

// Selection Sort
void selectionSort(vector<int>& arr) {
    int comparisons = 0, swaps = 0;
    for (int i = 0; i < arr.size() - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < arr.size(); j++) {
            comparisons++;
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }
        if (minIndex != i) {
            swap(arr[i], arr[minIndex]);
            swaps++;
        }
    }
    cout << "Selection Sort Comparisons: " << comparisons << " Swaps: " << swaps << endl;
}

// Bubble Sort
void bubbleSort(vector<int>& arr) {
    int comparisons = 0, swaps = 0;
    for (int i = 0; i < arr.size() - 1; i++) {
        for (int j = 0; j < arr.size() - i - 1; j++) {
            comparisons++;
            if (arr[j] > arr[j + 1]) {
                swap(arr[j], arr[j + 1]);
                swaps++;
            }
        }
    }
    cout << "Bubble Sort Comparisons: " << comparisons << " Swaps: " << swaps << endl;
}

int main() {
    vector<int> data = {34, 2, 41, 30, 17, 0, 57};  // Sample data
    vector<int> temp;

    // Insertion Sort
    temp = data;
    insertionSort(temp);

    // Selection Sort
    temp = data;
    selectionSort(temp);

    // Bubble Sort
    temp = data;
    bubbleSort(temp);

    return 0;
}
