#include <iostream>
#include <vector>
using namespace std;
int searchBruteForce(vector<int>& arr, int e) {
    int n = arr.size();
    for (int i = 0; i < n; i++) {
        if (arr[i] == e) return i;
    }
    return -1;
}
int main() {
    int n, e;
    cout<< "Enter size of array: ";
    cin>> n;
    vector<int> arr(n);
    cout<< "Enter elements of rotated sorted array: ";

    for (int i = 0; i < n; i++) {
        cin>>arr[i];
    }
    cout<<"Enter element to search: ";
    cin>>e;
    int index = searchBruteForce(arr, e);
    if(index != -1 )
        cout<<"Index of element " <<e<< " is : "<< index << endl;
    else{
        cout<<"Element "<<e<<" not found in array ."<<endl;
    }
    return 0;
}