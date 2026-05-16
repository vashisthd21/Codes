#include <iostream>
#include <climits>
using namespace std;
struct Process {
    int pid;
    int arrival;
    int burst;
    int remaining;
    int completion;
    int waiting;
    int turnaround;
};
void findAvgTime(Process proc[], int n) {
    int currentTime = 0, completed = 0, idleTime = 0;
    float totalWaiting = 0, totalTurnaround = 0, totalBurst = 0;
    int minIndex = -1, minRemaining = INT_MAX;
    while (completed < n) {
        minIndex = -1;
        minRemaining = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (proc[i].arrival <= currentTime && proc[i].remaining > 0 && proc[i].remaining < minRemaining) {
                minRemaining = proc[i].remaining;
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
        proc[i].remaining = proc[i].burst;
    }
    findAvgTime(proc, n);
    return 0;
}
