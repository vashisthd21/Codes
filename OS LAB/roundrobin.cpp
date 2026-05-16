#include <iostream>
#include <queue>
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
void findAvgTime(Process proc[], int n, int timeQuantum) {
    queue<int> readyQueue;
    int currentTime = 0, completed = 0, idleTime = 0;
    float totalWaiting = 0, totalTurnaround = 0, totalBurst = 0;
    bool inQueue[n] = {false};
    int i = 0;
    while (i < n && proc[i].arrival == 0) {
        readyQueue.push(i);
        inQueue[i] = true;
        i++;
    }
    while (completed < n) {
        if (readyQueue.empty()) {
            currentTime++;
            idleTime++;
            for (int j = 0; j < n; j++) {
                if (proc[j].arrival == currentTime) {
                    readyQueue.push(j);
                    inQueue[j] = true;
                }
            }
        } else {
            int index = readyQueue.front();
            readyQueue.pop();
            if (proc[index].remaining > timeQuantum) {
                proc[index].remaining -= timeQuantum;
                currentTime += timeQuantum;
            } else {
                currentTime += proc[index].remaining;
                proc[index].remaining = 0;
                proc[index].completion = currentTime;
                proc[index].turnaround = proc[index].completion - proc[index].arrival;
                proc[index].waiting = proc[index].turnaround - proc[index].burst;
                totalWaiting += proc[index].waiting;
                totalTurnaround += proc[index].turnaround;
                totalBurst += proc[index].burst;
                completed++;
            }
            for (int j = 0; j < n; j++) {
                if (!inQueue[j] && proc[j].arrival <= currentTime && proc[j].remaining > 0) {
                    readyQueue.push(j);
                    inQueue[j] = true;
                }
            }
            if (proc[index].remaining > 0) {
                readyQueue.push(index);
            }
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
    int n, timeQuantum;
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
    cout << "Enter time quantum: ";
    cin >> timeQuantum;
    findAvgTime(proc, n, timeQuantum);
    return 0;
}
