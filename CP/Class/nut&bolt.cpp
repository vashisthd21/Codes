// 1- Given n nuts and n bolts such that there is one to one mapping between the nuts and
// bolts. Find for each nut its corresponding bolt. Comparison of nuts with nuts and bolts 
// with bolts is not allowed.(Brute O(N2))
#include <iostream>
#include <vector>
using namespace std;

void matchNutsAndBoltsBrute(vector<char>& nuts, vector<char>& bolts) {
    int n = nuts.size();
    vector<int> matchedIndices(n);

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if (nuts[i] == bolts[j]) {
                matchedIndices[i] = j;
                break;
            }
        }
    }

    cout << "Matched Pairs (Nut - Bolt index):\n";
    for (int i = 0; i < n; i++) {
        cout << "Nut " << nuts[i] << " at index "<<i<<" is matched with Bolt at index " << matchedIndices[i] << endl;
    }
}

int main() {
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    vector<char> nuts(n);
    vector<char> bolts(n);

    cout << "Enter nuts array : ";
    for (int i = 0; i < n; i++) {
        cin >> nuts[i];
    }

    cout << "Enter bolts array : ";
    for (int i = 0; i < n; i++) {
        cin >> bolts[i];
    }

    matchNutsAndBoltsBrute(nuts, bolts);

    return 0;
}
