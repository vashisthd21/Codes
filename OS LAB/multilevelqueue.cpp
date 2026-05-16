#include <iostream>
#include <queue>
using namespace std;
struct Process {
    int pid;
    int arrival;
    int burst;
    int priority;
    int remaining;
    int completion;
    int waiting;
    int turnaround;
};
// Function to execute Round Robin Scheduling for Foreground Queue
void roundRobin(queue<Process *> &q, int timeQuantum, int &currentTime, int &idleTime) {
    while (!q.empty()) {
        Process *p = q.front();
        q.pop();
        if (currentTime < p->arrival) {
            idleTime += (p->arrival - currentTime); // CPU idle time
            currentTime = p->arrival;
        }
        if (p->remaining > timeQuantum) {
            p->remaining -= timeQuantum;
            currentTime += timeQuantum;
            q.push(p);
        } else {
            currentTime += p->remaining;
            p->remaining = 0;
            p->completion = currentTime;
            p->turnaround = p->completion - p->arrival;
            p->waiting = p->turnaround - p->burst;
        }
    }
}
// Function to execute FCFS Scheduling for Background Queue
void fcfs(queue<Process *> &q, int &currentTime, int &idleTime) {
    while (!q.empty()) {
        Process *p = q.front();
        q.pop();
        if (currentTime < p->arrival) {
            idleTime += (p->arrival - currentTime); // CPU idle time
            currentTime = p->arrival;
        }
        currentTime += p->remaining;
        p->remaining = 0;
        p->completion = currentTime;
        p->turnaround = p->completion - p->arrival;
        p->waiting = p->turnaround - p->burst;
    }
}
void findAvgTime(Process proc[], int n, int timeQuantum) {
    queue<Process *> foregroundQueue; // Round Robin Queue
    queue<Process *> backgroundQueue; // FCFS Queue
    int totalBurstTime = 0;
    for (int i = 0; i < n; i++) {
        totalBurstTime += proc[i].burst; // Sum up total burst time
        if (proc[i].priority == 1)
            foregroundQueue.push(&proc[i]);
        else
            backgroundQueue.push(&proc[i]);
    }
    int currentTime = 0, idleTime = 0;
    // Execute Round Robin for Foreground Queue
    roundRobin(foregroundQueue, timeQuantum, currentTime, idleTime);
    // Execute FCFS for Background Queue
    fcfs(backgroundQueue, currentTime, idleTime);
    float totalWaiting = 0, totalTurnaround = 0;
    cout << "\nPID\tArrival\tBurst\tPriority\tCompletion\tTurnaround\tWaiting\n";
    for (int i = 0; i < n; i++) {
        cout << proc[i].pid << "\t" << proc[i].arrival << "\t" << proc[i].burst << "\t" << proc[i].priority
             << "\t\t" << proc[i].completion << "\t\t" << proc[i].turnaround << "\t\t" << proc[i].waiting << endl;
        totalWaiting += proc[i].waiting;
        totalTurnaround += proc[i].turnaround;
    }
    float avgWaitingTime = totalWaiting / n;
    float avgTurnaroundTime = totalTurnaround / n;
    float cpuUtilization = ((totalBurstTime * 1.0) / currentTime) * 100;
    cout << "\nAverage Waiting Time: " << avgWaitingTime;
    cout << "\nAverage Turnaround Time: " << avgTurnaroundTime;
    cout << "\nCPU Utilization: " << cpuUtilization << "%";
    cout << "\nCPU Idle Time: " << idleTime << endl;
}
int main() {
    int n, timeQuantum;
    cout << "Enter number of processes: ";
    cin >> n;
    Process proc[n];
    cout << "Enter arrival time, burst time, and priority (1 for Foreground, 2 for Background) for each process:\n";
    for (int i = 0; i < n; i++) {
        proc[i].pid = i + 1;
        cout << "Process " << proc[i].pid << " Arrival Time: ";
        cin >> proc[i].arrival;
        cout << "Process " << proc[i].pid << " Burst Time: ";
        cin >> proc[i].burst;
        cout << "Process " << proc[i].pid << " Priority (1=Foreground, 2=Background): ";
        cin >> proc[i].priority;
        proc[i].remaining = proc[i].burst;
    }
    cout << "Enter time quantum for Round Robin: ";
    cin >> timeQuantum;
    findAvgTime(proc, n, timeQuantum);
    return 0;
}
