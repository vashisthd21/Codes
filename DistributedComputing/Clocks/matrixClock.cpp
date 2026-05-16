#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

class Process {
public:
    int id;
    int n;
    vector<vector<int>> matrixClock;

    Process(int pid, int total) {
        id = pid;
        n = total;
        matrixClock.resize(n, vector<int>(n, 0));
    }

    vector<vector<int>> internalEvent(string name) {
        matrixClock[id][id]++;
        displayEvent(name);
        return matrixClock;
    }

    vector<vector<int>> sendEvent(string name) {
        matrixClock[id][id]++;
        displayEvent(name);
        return matrixClock;
    }

    vector<vector<int>> receiveEvent(string name, vector<vector<int>> msg, int sender) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrixClock[i][j] = max(matrixClock[i][j], msg[i][j]);
            }
        }
        matrixClock[id][id]++;
        vector<int> re=msg[sender];
        vector<int> prev=matrixClock[id];
        for(int i=0;i<n;i++){
            prev[i]=max(prev[i],re[i]);
        }
        matrixClock[id]=prev;
        displayEvent(name);
        return matrixClock;
    }

    vector<vector<int>> receiveInternalEvent(string name, vector<vector<int>> msg, int sender) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrixClock[i][j] = max(matrixClock[i][j], msg[i][j]);
            }
        }
        vector<int> re=msg[sender];
        vector<int> prev=matrixClock[id];
        for(int i=0;i<n;i++){
            prev[i]=max(prev[i],re[i]);
        }
        matrixClock[id]=prev;
        displayEvent(name);
        return matrixClock;
    }

    void displayEvent(string event) {
        cout << event << " ->\n";
        for (int i = 0; i < n; i++) {
            cout << "[ ";
            for (int j = 0; j < n; j++) {
                cout << matrixClock[i][j] << " ";
            }
            cout << "]\n";
        }
        cout << endl;
    }
};

int main() {
    Process P1(0, 3), P2(1, 3), P3(2, 3);

    vector<vector<int>> m1 = P1.sendEvent("p1e1");   
    vector<vector<int>> r1=P2.receiveEvent("p2e1_receiveFrom_p1", m1,0);       
    vector<vector<int>> m3 = P3.sendEvent("p3e1");   

    vector<vector<int>> r2 = P1.receiveEvent("p1e2_receiveFrom_p2",r1,1);  
    vector<vector<int>> r3=P2.receiveEvent("p2e2_receiveFrom_p3", m3, 2);     
    vector<vector<int>> r4 = P2.receiveEvent("p2e3_receiveFrom_p1",r2,0);   

    P3.receiveEvent("p3e2_receiveFrom_p2", r3, 1);
    P3.receiveInternalEvent("p3e2_receiveFrom_p2", r4, 1);

    return 0;
}

