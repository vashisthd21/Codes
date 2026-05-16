#include <iostream>
#include <climits>
using namespace std;
struct Process {
    int pid;
    int arrival;
    int burst;
    int remaining;
    int priority;
    int completion;
    int waiting;
    int turnaround;
};
void findAvgTime(Process proc[], int n) {
    int currentTime = 0, completed = 0, idleTime = 0;
    float totalWaiting = 0, totalTurnaround = 0, totalBurst = 0;
    while (completed < n) {
        int minIndex = -1, highestPriority = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (proc[i].arrival <= currentTime && proc[i].remaining > 0 && proc[i].priority < highestPriority) {
                highestPriority = proc[i].priority;
                minIndex = i;
            }
        }
        if (minIndex == -1) {
            currentTime++;
            idleTime++;
        } else {
            proc[minIndex].remaining--;
            if (proc[minIndex].remaining == 0) {
                completed++;
                proc[minIndex].completion = currentTime + 1;
                proc[minIndex].turnaround = proc[minIndex].completion - proc[minIndex].arrival;
                proc[minIndex].waiting = proc[minIndex].turnaround - proc[minIndex].burst;
                totalWaiting += proc[minIndex].waiting;
                totalTurnaround += proc[minIndex].turnaround;
                totalBurst += proc[minIndex].burst;
            }
            currentTime++;
        }
    }
    float cpuUtilization = ((totalBurst / currentTime) * 100);
    cout << "\nPID\tArrival\tBurst\tPriority\tCompletion\tTurnaround\tWaiting\n";
    for (int i = 0; i < n; i++) {
        cout << proc[i].pid << "\t" << proc[i].arrival << "\t" << proc[i].burst
             << "\t" << proc[i].priority << "\t\t" << proc[i].completion << "\t\t" 
             << proc[i].turnaround << "\t\t" << proc[i].waiting << endl;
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
    cout << "Enter arrival time, burst time, and priority for each process:\n";
    for (int i = 0; i < n; i++) {
        proc[i].pid = i + 1;
        cout << "Process " << proc[i].pid << " Arrival Time: ";
        cin >> proc[i].arrival;
        cout << "Process " << proc[i].pid << " Burst Time: ";
        cin >> proc[i].burst;
        cout << "Process " << proc[i].pid << " Priority: ";
        cin >> proc[i].priority;
        proc[i].remaining = proc[i].burst;
    }
    findAvgTime(proc, n);
    return 0;
}
