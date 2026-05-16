#include <bits/stdc++.h>
using namespace std;
bool search(int key, vector<int>& fr) {
    for (int i = 0; i < fr.size(); i++)
        if (fr[i] == key)
            return true;
    return false;
}
int predict(int pg[], vector<int>& fr, int pn, int index) {
    int res = -1, farthest = index;
    for (int i = 0; i < fr.size(); i++) {
        int j;
        for (j = index; j < pn; j++) {
            if (fr[i] == pg[j]) {
                if (j > farthest) {
                    farthest = j;
                    res = i;
                }
                break;
            }
        }
        if (j == pn)
            return i;
    }
    return (res == -1) ? 0 : res;
}
void optimalPage(int pg[], int pn, int fn) {
    vector<int> fr;
    int hit = 0;
    for (int i = 0; i < pn; i++) {
        if (search(pg[i], fr)) {
            hit++;
            continue;
        }
        if (fr.size() < fn)
            fr.push_back(pg[i]);
        else {
            int j = predict(pg, fr, pn, i + 1);
            fr[j] = pg[i];
        }
    }
    cout << "\nNo. of hits = " << hit << endl;
    cout << "No. of misses = " << pn - hit << endl;
    cout<< "hit ratio is "<< (1.0)*hit/pn<<endl;
    cout<< "miss ratio is "<< (1.0)*(pn-hit)/pn<<endl;
}
int main() {
    int pn, fn;
    cout << "Enter the number of pages: ";
    cin >> pn;
    int pg[pn];
    cout << "Enter the page reference string:\n";
    for (int i = 0; i < pn; i++) {
        cin >> pg[i];
    }
    cout << "Enter the number of frames: ";
    cin >> fn;
    optimalPage(pg, pn, fn);
    return 0;
}

