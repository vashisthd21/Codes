// 2- Given a sorted array of n unique integers that have been rotated unknown number of times.
// Find the index of a given element e in the array. (Brute(O(N)))

#include <iostream>
#include <vector>
using namespace std;

int searchBrute(vector<int>& arr, int e) {
    for (int i = 0; i < arr.size(); i++) {
        if (arr[i] == e) return i;
    }
    return -1; 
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

    int index = searchBrute(arr, e);
    if(index != -1 )
        cout << "Index of element " <<e<< " is : "<< index << endl;
    else{
        cout<<"Element "<<e<<" not found in array ."<<endl;
    }
    return 0;
}