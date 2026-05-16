#include <iostream>
#include <vector>
using namespace std;

int binarySearch(vector<int>& arr, int low, int high, int e) {
    while (low <= high) {
        int mid = (low + high) / 2;
        if (arr[mid] == e) return mid;
        else if (arr[mid] < e) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}

int findPivotElement(vector<int>& arr, int low, int high) {
    while (low < high) {
        int mid = (low + high) / 2;
        if (arr[mid] > arr[high]) low = mid + 1;
        else high = mid;
    }
    return low; 
}

int searchOptimal(vector<int>& arr, int e) {
    int n = arr.size();
    int pivot = findPivotElement(arr, 0, n - 1);

    if (arr[pivot] <= e && e <= arr[n - 1])
        return binarySearch(arr, pivot, n - 1, e);
    else
        return binarySearch(arr, 0, pivot - 1, e);
}

int main() {
    int n, e;
    cout << "Enter size of array: ";
    cin >> n;

    vector<int> arr(n);
    cout << "Enter elements of rotated sorted array: ";
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    cout << "Enter element to search: ";
    cin >> e;

    int index = searchOptimal(arr, e);
    if(index != -1)
        cout << "Index of element " <<e<< " is : "<< index << endl;
    else{
        cout<<"Element "<<e<<" not found in array ."<<endl;
    }
    return 0;
}