#include<iostream>
#include <vector>
#include <algorithm> 
#include <iomanip>
#include <climits>
using namespace std;

struct Job {
    int id;
    int arrivalTime;
    int burstTime;
    int waitingTime = 0;
    int turnAroundTime = 0;
};

bool compareByArrival(const Job &a, const Job &b) {
    return a.arrivalTime < b.arrivalTime;
}

void calculateTimes(vector<Job> &jobs, vector<int> &executionOrder) {
    int currentTime = 0;
    int completedCount = 0;
    int n = jobs.size();
    vector<bool> completed(n, false);

    while (completedCount < n) {
        int idx = -1;
        int minBurstTime = INT_MAX;

        for (int i = 0; i < n; i++) {
            if (!completed[i] && jobs[i].arrivalTime <= currentTime && jobs[i].burstTime < minBurstTime) {
                minBurstTime = jobs[i].burstTime;
                idx = i;
            }
        }

        if (idx != -1) {
            Job &job = jobs[idx];
            job.waitingTime = currentTime - job.arrivalTime;
            job.turnAroundTime = job.waitingTime + job.burstTime;
            currentTime += job.burstTime;
            completed[idx] = true;
            executionOrder.push_back(job.id); 
            completedCount++;
        } else {
            currentTime++; // CPU is idle
        }
    }
}

void printExecutionOrder(const vector<int> &executionOrder) {
    cout << "\nOrder of execution of jobs: ";
    for (int id : executionOrder) {
        cout << "Job" << id << " ";
    }
    cout << endl;
}

void printResults(const vector<Job> &jobs) {
    cout << "\nJob\tArrival\tBurst\tWaiting\tTurnaround\n";
    for (const auto &job : jobs) {
        cout << "Job" << job.id << "\t" << job.arrivalTime << "\t" << job.burstTime
             << "\t" << job.waitingTime << "\t" << job.turnAroundTime << endl;
    }
    double totalWaitingTime = 0, totalTurnAroundTime = 0;
    for (const auto &job : jobs) {
        totalWaitingTime += job.waitingTime;
        totalTurnAroundTime += job.turnAroundTime;
    }
    cout << fixed << setprecision(2);
    cout << "\nAverage Waiting Time: " << totalWaitingTime / jobs.size() << endl;
    cout << "Average Turnaround Time: " << totalTurnAroundTime / jobs.size() << endl;
}

int main() {
    int n;
    cout << "Enter the number of jobs: ";
    cin >> n;

    vector<Job> jobs(n);
    for (int i = 0; i < n; i++) {
        jobs[i].id = i + 1;
        cout << "Enter arrival time and burst time for Job " << jobs[i].id << ": ";
        cin >> jobs[i].arrivalTime >> jobs[i].burstTime;
    }

    sort(jobs.begin(), jobs.end(), compareByArrival);

    vector<int> executionOrder;
    calculateTimes(jobs, executionOrder);

    cout << "\nJob scheduling based on Shortest Job First basis:\n";
    printExecutionOrder(executionOrder);
    printResults(jobs);

    return 0;
}
