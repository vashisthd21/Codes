// 1- Given n nuts and n bolts such that there is one to one mapping between the nuts and
// bolts. Find for each nut its corresponding bolt. Comparison of nuts with nuts and bolts 
// with bolts is not allowed.(Optimal O(NlogN))

#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

int partition(vector<char>& arr, int low, int high, char pivot) {
    int i = low;
    for (int j = low; j < high; j++) {
        if (arr[j] > pivot) {
            swap(arr[i], arr[j]);
            i++;
        } else if (arr[j] == pivot) {
            swap(arr[j], arr[high]); 
            j--;
        }
    }
    swap(arr[i], arr[high]); 
    return i;
}

void matchNutsAndBolts(vector<char>& nuts, vector<char>& bolts, int low, int high) {
    if (low < high) {
        int pivotIndex = partition(nuts, low, high, bolts[high]);
        partition(bolts, low, high, nuts[pivotIndex]);

        matchNutsAndBolts(nuts, bolts, low, pivotIndex - 1);
        matchNutsAndBolts(nuts, bolts, pivotIndex + 1, high);
    }
}

void printMatchedPairs(vector<char>& nuts, vector<char>& bolts) {
    cout << "Matched Pairs (Nut - Bolt):\n";
    for (int i = 0; i < nuts.size(); i++) {
        cout << nuts[i] << " - " << bolts[i] << endl;
    }
}

int main() {
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    vector<char> nuts(n), bolts(n);

    cout << "Enter nuts array: ";
    for (int i = 0; i < n; i++) {
        cin >> nuts[i];
    }

    cout << "Enter bolts array: ";
    for (int i = 0; i < n; i++) {
        cin >> bolts[i];
    }

    matchNutsAndBolts(nuts, bolts, 0, n - 1);

    cout << "\nMatched Nuts and Bolts:\n";
    printMatchedPairs(nuts, bolts);

    return 0;
}