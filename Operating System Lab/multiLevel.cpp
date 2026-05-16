#include <iostream>
#include <vector>
#include <queue>
#include <iomanip>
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

// Round Robin for Foreground Processes
void roundRobin(queue<Process*>& q, int timeQuantum, int& currentTime, int& idleTime) {
    while (!q.empty()) {
        Process* p = q.front();
        q.pop();
        if (currentTime < p->arrival) {
            idleTime += (p->arrival - currentTime);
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

// FCFS for Background Processes
void fcfs(queue<Process*>& q, int& currentTime, int& idleTime) {
    while (!q.empty()) {
        Process* p = q.front();
        q.pop();
        if (currentTime < p->arrival) {
            idleTime += (p->arrival - currentTime);
            currentTime = p->arrival;
        }
        currentTime += p->remaining;
        p->remaining = 0;
        p->completion = currentTime;
        p->turnaround = p->completion - p->arrival;
        p->waiting = p->turnaround - p->burst;
    }
}

void scheduleProcesses(vector<Process>& processes, int timeQuantum) {
    queue<Process*> foregroundQueue;
    queue<Process*> backgroundQueue;
    int totalBurstTime = 0;

    for (auto& p : processes) {
        totalBurstTime += p.burst;
        if (p.priority == 1)
            foregroundQueue.push(&p);
        else
            backgroundQueue.push(&p);
    }

    int currentTime = 0, idleTime = 0;

    roundRobin(foregroundQueue, timeQuantum, currentTime, idleTime);
    fcfs(backgroundQueue, currentTime, idleTime);

    double totalWaiting = 0, totalTurnaround = 0;
    cout << "\nPID\tArrival\tBurst\tPriority\tCompletion\tTurnaround\tWaiting\n";
    for (const auto& p : processes) {
        cout << p.pid << "\t" << p.arrival << "\t" << p.burst << "\t" << p.priority
             << "\t\t" << p.completion << "\t\t" << p.turnaround << "\t\t" << p.waiting << endl;
        totalWaiting += p.waiting;
        totalTurnaround += p.turnaround;
    }

    cout << fixed << setprecision(2);
    cout << "\nAverage Waiting Time: " << totalWaiting / processes.size();
    cout << "\nAverage Turnaround Time: " << totalTurnaround / processes.size();
    cout << "\nCPU Utilization: " << ((totalBurstTime * 1.0) / currentTime) * 100 << "%";
    cout << "\nCPU Idle Time: " << idleTime << endl;
}

int main() {
    int n, timeQuantum;
    cout << "Enter number of processes: ";
    cin >> n;

    vector<Process> processes(n);
    for (int i = 0; i < n; i++) {
        processes[i].pid = i + 1;
        cout << "Process " << processes[i].pid << " Arrival Time: ";
        cin >> processes[i].arrival;
        cout << "Process " << processes[i].pid << " Burst Time: ";
        cin >> processes[i].burst;
        cout << "Process " << processes[i].pid << " Priority (1=Foreground, 2=Background): ";
        cin >> processes[i].priority;
        processes[i].remaining = processes[i].burst;
    }

    cout << "Enter time quantum for Round Robin: ";
    cin >> timeQuantum;

    scheduleProcesses(processes, timeQuantum);
    return 0;
}
