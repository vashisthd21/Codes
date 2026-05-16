
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

void mergeOptimal(vector<int> &A, vector<int> &B) {
    A.insert(A.end(), B.begin(), B.end()); 
    make_heap(A.begin(), A.end());
}

int main() {
    int m, n, val;
    cout << "Enter number of elements in A: ";
    cin >> m;
    vector<int> A(m);
    
    cout << "Enter " << m << " elements for A: ";
    for (int i = 0; i < m; i++) {
        cin >> A[i];
    }

    make_heap(A.begin(), A.end());

    cout << "Enter number of elements in B: ";
    cin >> n;
    vector<int> B(n);
    
    cout << "Enter " << n << " elements for B: ";
    for (int i = 0; i < n; i++) {
        cin >> B[i];
    }

    mergeOptimal(A, B);

    cout << "\nMerged Max Priority Queue:\n";
    for (int x : A) cout << x << " ";
}