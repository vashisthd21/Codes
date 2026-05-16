#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

struct Process {
    int id;
    int burstTime;
    int priority;
};

bool comparePriority(Process a, Process b) {
    return a.priority < b.priority;
}

void prioritySchedulingNonPreemptive(vector<Process>& processes) {
    sort(processes.begin(), processes.end(), comparePriority);
    int totalTime = 0;
    cout << "Process Execution Order (Non-Preemptive Priority Scheduling):" << endl;
    for (auto& process : processes) {
        cout << "P" << process.id << " ";
        totalTime += process.burstTime;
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
    }

    prioritySchedulingNonPreemptive(processes);
    return 0;
}
