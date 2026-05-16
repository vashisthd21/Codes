#include <iostream>
#include <vector>

using namespace std;

class BankersAlgorithm {
public:
    int n, m; // Number of processes (n) and resources (m)
    vector<vector<int>> maxNeed, allocated, need;
    vector<int> available;

    void getInput() {
        cout << "Enter the number of processes: ";
        cin >> n;
        cout << "Enter the number of resource types: ";
        cin >> m;

        maxNeed.resize(n, vector<int>(m));
        allocated.resize(n, vector<int>(m));
        need.resize(n, vector<int>(m));
        available.resize(m);

        cout << "\nEnter the Max Need matrix:\n";
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                cin >> maxNeed[i][j];

        cout << "\nEnter the Allocated matrix:\n";
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                cin >> allocated[i][j];

        cout << "\nEnter the Available resources:\n";
        for (int j = 0; j < m; j++)
            cin >> available[j];

        calculateNeed();
    }

    void calculateNeed() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                need[i][j] = maxNeed[i][j] - allocated[i][j];
    }

    bool isSafeState() {
        vector<bool> finished(n, false);
        vector<int> work = available;
        vector<int> safeSequence;

        int count = 0;
        while (count < n) {
            bool found = false;
            for (int i = 0; i < n; i++) {
                if (!finished[i]) {
                    bool canAllocate = true;
                    for (int j = 0; j < m; j++) {
                        if (need[i][j] > work[j]) {
                            canAllocate = false;
                            break;
                        }
                    }
                    if (canAllocate) {
                        for (int j = 0; j < m; j++)
                            work[j] += allocated[i][j];

                        safeSequence.push_back(i);
                        finished[i] = true;
                        count++;
                        found = true;
                    }
                }
            }
            if (!found) return false; 
        }

        // Print Safe Sequence
        cout << "Safe Sequence: ";
        for (int i : safeSequence)
            cout << "P" << i << " ";
        cout << endl;
        
        return true;
    }
};

int main() {
    BankersAlgorithm ba;
    ba.getInput();
    
    if (ba.isSafeState()) 
        cout << "System is in a safe state.\n";
    else 
        cout << "System is in an unsafe state.\n";

    return 0;
}