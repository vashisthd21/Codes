#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

struct Process {
    int id;
    int burstTime;
    int remainingTime;
    int priority;
};

bool comparePriority(Process a, Process b) {
    return a.priority < b.priority;
}

void prioritySchedulingPreemptive(vector<Process>& processes) {
    sort(processes.begin(), processes.end(), comparePriority);
    int totalTime = 0;
    int completed = 0;
    int n = processes.size();
    vector<int> remainingTime(n);
    for (int i = 0; i < n; i++) {
        remainingTime[i] = processes[i].burstTime;
    }

    while (completed < n) {
        int idx = -1;
        int minPriority = 9999;
        for (int i = 0; i < n; i++) {
            if (remainingTime[i] > 0 && processes[i].priority < minPriority) {
                minPriority = processes[i].priority;
                idx = i;
            }
        }

        if (idx != -1) {
            remainingTime[idx]--;
            totalTime++;
            cout << "P" << processes[idx].id << " ";
            if (remainingTime[idx] == 0) {
                completed++;
            }
        }
    }
    cout << endl;
    cout << "Total Time to Execute All Processes: " << totalTime << " units" << endl;
}

int main() {
    int n;
    cout << "Enter number of processes: ";
    cin >> n;

    vector<Process> processes(n);
    for (int i = 0; i < n; i++) {
        cout << "Enter burst time and priority for Process " << i + 1 << ": ";
        cin >> processes[i].burstTime >> processes[i].priority;
        processes[i].id = i + 1;
        processes[i].remainingTime = processes[i].burstTime;
    }

    prioritySchedulingPreemptive(processes);
    return 0;
}
