#include <iostream>
#include <vector>
using namespace std;

bool calculateSafeSequence(int n, int r, vector<vector<int>> &allocMatrix, vector<vector<int>> &needMatrix,
                           vector<int> &avail, vector<int> &safeSeq) {
    vector<int> tempAvail = avail;
    vector<int> finish(n, 0);
    safeSeq.clear();

    bool flag = true;
    while (flag) {
        flag = false;
        for (int i = 0; i < n; i++) {
            if (!finish[i]) {
                bool canAllocate = true;
                for (int j = 0; j < r; j++) {
                    if (needMatrix[i][j] > tempAvail[j]) {
                        canAllocate = false;
                        break;
                    }
                }
                if (canAllocate) {
                    for (int j = 0; j < r; j++)
                        tempAvail[j] += allocMatrix[i][j];
                    safeSeq.push_back(i);
                    finish[i] = 1;
                    flag = true;
                }
            }
        }
    }

    return safeSeq.size() == n;
}

int main() {
    int n, r;
    cout << "Enter the number of Processes: ";
    cin >> n;
    cout << "Enter the number of Resources: ";
    cin >> r;

    vector<vector<int>> maxMatrix(n, vector<int>(r));
    vector<vector<int>> allocMatrix(n, vector<int>(r));
    vector<vector<int>> needMatrix(n, vector<int>(r));
    vector<int> avail(r);

    cout << "Enter the Max Matrix:\n";
    for (int i = 0; i < n; i++)
        for (int j = 0; j < r; j++)
            cin >> maxMatrix[i][j];

    cout << "Enter the Allocation Matrix:\n";
    for (int i = 0; i < n; i++)
        for (int j = 0; j < r; j++)
            cin >> allocMatrix[i][j];

    cout << "Enter the Available Resources:\n";
    for (int j = 0; j < r; j++)
        cin >> avail[j];

    for (int i = 0; i < n; i++)
        for (int j = 0; j < r; j++)
            needMatrix[i][j] = maxMatrix[i][j] - allocMatrix[i][j];

    vector<int> safeSeq;
    if (calculateSafeSequence(n, r, allocMatrix, needMatrix, avail, safeSeq)) {
        cout << "\nThe system is in a safe state. Safe sequence: ";
        for (int i : safeSeq)
            cout << "P" << i << "  ";
        cout << "\n";
    } else {
        cout << "\nThe system is in an unsafe state. Deadlock detected.\n";
    }

    int c, pid;
    cout << "\nDo you want to make an additional request for any process? (1=Yes | 0=No): ";
    cin >> c;

    if (c == 1) {
        cout << "\nEnter process number (0-based index): ";
        cin >> pid;

        if (pid < 0 || pid >= n) {
            cout << "Invalid process number!\n";
            return 0;
        }

        vector<int> req(r);
        cout << "\nEnter additional request:\n";
        for (int i = 0; i < r; i++) {
            cout << "Request for resource " << i + 1 << ": ";
            cin >> req[i];
        }

        bool canGrant = true;

        for (int i = 0; i < r; i++) {
            if (req[i] > needMatrix[pid][i]) {
                cout << "Request exceeds process's maximum need.\n";
                canGrant = false;
            }
            if (req[i] > avail[i]) {
                cout << "Request exceeds available resources.\n";
                canGrant = false;
            }
        }

        if (canGrant) {
            for (int i = 0; i < r; i++) {
                avail[i] -= req[i];
                allocMatrix[pid][i] += req[i];
                needMatrix[pid][i] -= req[i];
            }

            if (calculateSafeSequence(n, r, allocMatrix, needMatrix, avail, safeSeq)) {
                cout << "Request can be granted. The system remains in a safe state.\nSafe sequence: ";
                for (int i : safeSeq)
                    cout << "P" << i << " ";
                cout << "\n";
            } else {
                cout << "Request cannot be granted. Unsafe state would result. Rolling back.\n";
                for (int i = 0; i < r; i++) {
                    avail[i] += req[i];
                    allocMatrix[pid][i] -= req[i];
                    needMatrix[pid][i] += req[i];
                }
            }
        }
    }

    return 0;
}
