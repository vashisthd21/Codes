#include <iostream>
#include <algorithm>
#include <climits>
using namespace std;
struct Process {
    int pid;
    int arrival;
    int burst;
    int completion;
    int waiting;
    int turnaround;
    bool completed;
};
bool compareArrival(Process a, Process b) {
    return a.arrival < b.arrival;
}
void findAvgTime(Process proc[], int n) {
    sort(proc, proc + n, compareArrival);
    int completed = 0, currentTime = 0, idleTime = 0;
    float totalWaiting = 0, totalTurnaround = 0, totalBurst = 0;
    while (completed < n) {
        int minIndex = -1, minBurst = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (!proc[i].completed && proc[i].arrival <= currentTime && proc[i].burst < minBurst) {
                minBurst = proc[i].burst;
                minIndex = i;
            }
        }
        if (minIndex == -1) {
            currentTime++;
            idleTime++;
        } else {
            if (proc[minIndex].arrival > currentTime) {
                idleTime += (proc[minIndex].arrival - currentTime);
                currentTime = proc[minIndex].arrival;
            }
            proc[minIndex].completion = currentTime + proc[minIndex].burst;
            proc[minIndex].turnaround = proc[minIndex].completion - proc[minIndex].arrival;
            proc[minIndex].waiting = proc[minIndex].turnaround - proc[minIndex].burst;
            proc[minIndex].completed = true;
            totalWaiting += proc[minIndex].waiting;
            totalTurnaround += proc[minIndex].turnaround;
            totalBurst += proc[minIndex].burst;
            currentTime = proc[minIndex].completion;
            completed++;
        }
    }
    float cpuUtilization = ((totalBurst / currentTime) * 100);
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
        proc[i].completed = false;
        cout << "Process " << proc[i].pid << " Arrival Time: ";
        cin >> proc[i].arrival;
        cout << "Process " << proc[i].pid << " Burst Time: ";
        cin >> proc[i].burst;
    }
    findAvgTime(proc, n);
    return 0;
}
