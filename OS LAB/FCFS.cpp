#include <iostream>
#include <algorithm>
using namespace std;
struct Process {
    int pid;
    int arrival;
    int burst;
    int completion;
    int waiting;
    int turnaround;
};
bool compareArrival(Process a, Process b) {
    return a.arrival < b.arrival;
}
void findAvgTime(Process proc[], int n) {
    sort(proc, proc + n, compareArrival);
    int idleTime = 0;
    proc[0].completion = proc[0].arrival + proc[0].burst;
    proc[0].turnaround = proc[0].completion - proc[0].arrival;
    proc[0].waiting = proc[0].turnaround - proc[0].burst;
    for (int i = 1; i < n; i++) {
        if (proc[i].arrival > proc[i - 1].completion) {
            idleTime += proc[i].arrival - proc[i - 1].completion;
            proc[i].completion = proc[i].arrival + proc[i].burst;
        } else {
            proc[i].completion = proc[i - 1].completion + proc[i].burst;
        }
        proc[i].turnaround = proc[i].completion - proc[i].arrival;
        proc[i].waiting = proc[i].turnaround - proc[i].burst;
    }
    float totalWaiting = 0, totalTurnaround = 0;
    int totalBurstTime = 0;
    for (int i = 0; i < n; i++) {
        totalWaiting += proc[i].waiting;
        totalTurnaround += proc[i].turnaround;
        totalBurstTime += proc[i].burst;
    }
    float cpuUtilization = ((float)totalBurstTime / (proc[n - 1].completion)) * 100;
    cout << "\nPID\tArrival\tBurst\tCompletion\tTurnaround\tWaiting\n";
    for (int i = 0; i < n; i++) {
        cout << proc[i].pid << "\t" << proc[i].arrival << "\t" << proc[i].burst
             << "\t" << proc[i].completion << "\t\t" << proc[i].turnaround << "\t\t" << proc[i].waiting << endl;
    }
    cout << "\nAverage Waiting Time: " << (totalWaiting / n);
    cout << "\nAverage Turnaround Time: " << (totalTurnaround / n);
    cout << "\nCPU Utilization: " << cpuUtilization << " %";
    cout << "\nCPU Idle Time: " << idleTime << " units\n";
}
int main() {
    int n;
    cout << "Enter number of processes: ";
    cin >> n;
    Process proc[n];
    cout << "Enter arrival time and burst time for each process:\n";
    for (int i = 0; i < n; i++) {
        proc[i].pid = i + 1;
        cout << "Process " << proc[i].pid << " Arrival Time: ";
        cin >> proc[i].arrival;
        cout << "Process " << proc[i].pid << " Burst Time: ";
        cin >> proc[i].burst;
    }
    findAvgTime(proc, n);
    return 0;
}
