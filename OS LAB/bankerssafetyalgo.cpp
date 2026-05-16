#include <iostream>
using namespace std;
void calculateNeed(int need[10][10], int maxm[10][10], int allot[10][10], int P, int R) {
    for (int i = 0; i < P; i++)
        for (int j = 0; j < R; j++)
            need[i][j] = maxm[i][j] - allot[i][j];
}
bool isSafe(int processes[10], int avail[10], int maxm[10][10], int allot[10][10], int P, int R) {
    int need[10][10];
    calculateNeed(need, maxm, allot, P, R);
    bool finish[10] = {0};
    int safeSeq[10];
    int work[10];
    for (int i = 0; i < R; i++)
        work[i] = avail[i];
    int count = 0;
    while (count < P) {
        bool found = false;
        for (int p = 0; p < P; p++) {
            if (!finish[p]) {
                int j;
                for (j = 0; j < R; j++)
                    if (need[p][j] > work[j])
                        break;
                if (j == R) {
                    for (int k = 0; k < R; k++)
                        work[k] += allot[p][k];
                    safeSeq[count++] = p;
                    finish[p] = 1;
                    found = true;
                }
            }
        }
        if (!found) {
            cout << "System is not in a safe state";
            return false;
        }
    }
    cout << "System is in a safe state.\nSafe sequence is: ";
    for (int i = 0; i < P; i++)
        cout << safeSeq[i] << " ";
    return true;
}
int main() {
    int P, R;
    cout << "Enter number of processes: ";
    cin >> P;
    cout << "Enter number of resources: ";
    cin >> R;
    int processes[10];
    for (int i = 0; i < P; i++)
        processes[i] = i;
    int avail[10];
    cout << "Enter available resources: ";
    for (int i = 0; i < R; i++)
        cin >> avail[i];
    int maxm[10][10], allot[10][10];
    cout << "Enter maximum resource matrix: \n";
    for (int i = 0; i < P; i++)
        for (int j = 0; j < R; j++)
            cin >> maxm[i][j];
    cout << "Enter allocation matrix: \n";
    for (int i = 0; i < P; i++)
        for (int j = 0; j < R; j++)
            cin >> allot[i][j];
    isSafe(processes, avail, maxm, allot, P, R);
    return 0;
}
