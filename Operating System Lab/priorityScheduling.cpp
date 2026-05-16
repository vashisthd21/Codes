#include <iostream>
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
    int priority;
    int startTime = -1;
    int completionTime = -1;
};

bool compareByArrival(const Job &a, const Job &b) {
    return a.arrivalTime < b.arrivalTime;
}

void calculateTimes(vector<Job> &jobs, vector<pair<int, int>> &executionTimeline) {
    int currentTime = 0;
    int completed = 0;
    int n = jobs.size();
    vector<bool> done(n, false);

    while (completed < n) {
        int idx = -1;
        int highestPriority = INT_MAX;

        for (int i = 0; i < n; ++i) {
            if (!done[i] && jobs[i].arrivalTime <= currentTime && jobs[i].priority < highestPriority) {
                highestPriority = jobs[i].priority;
                idx = i;
            }
        }

        if (idx != -1) {
            Job &job = jobs[idx];
            job.startTime = currentTime;
            job.waitingTime = currentTime - job.arrivalTime;
            currentTime += job.burstTime;
            job.completionTime = currentTime;
            job.turnAroundTime = job.completionTime - job.arrivalTime;

            executionTimeline.emplace_back(job.startTime, job.id);
            done[idx] = true;
            completed++;
        } else {
            // CPU is idle
            executionTimeline.emplace_back(currentTime, -1); 
            currentTime++;
        }
    }
}

void printExecutionTimeline(const vector<pair<int, int>> &timeline) {
    cout << "\nExecution Timeline:\n";
    cout << "Time\tJob\n";
    cout << "----------------\n";
    for (auto &[time, jobId] : timeline) {
        cout << time << "\t";
        if (jobId == -1)
            cout << "IDLE";
        else
            cout << "Job" << jobId;
        cout << "\n";
    }
}

void printResults(const vector<Job> &jobs) {
    cout << "\nJob\tArrival\tBurst\tPriority\tWaiting\tTurnaround\tCompletion\n";
    cout << "--------------------------------------------------------------------------\n";
    for (const auto &job : jobs) {
        cout << "Job" << job.id << "\t"
             << job.arrivalTime << "\t"
             << job.burstTime << "\t"
             << job.priority << "\t\t"
             << job.waitingTime << "\t"
             << job.turnAroundTime << "\t\t"
             << job.completionTime << endl;
    }

    double totalWaiting = 0, totalTurnaround = 0;
    for (const auto &job : jobs) {
        totalWaiting += job.waitingTime;
        totalTurnaround += job.turnAroundTime;
    }

    cout << fixed << setprecision(2);
    cout << "\nAverage Waiting Time: " << totalWaiting / jobs.size() << endl;
    cout << "Average Turnaround Time: " << totalTurnaround / jobs.size() << endl;
}

int main() {
    int n;
    cout << "Enter the number of jobs: ";
    cin >> n;

    vector<Job> jobs(n);
    for (int i = 0; i < n; ++i) {
        jobs[i].id = i + 1;
        cout << "Enter arrival time, burst time, and priority for Job " << jobs[i].id << ": ";
        cin >> jobs[i].arrivalTime >> jobs[i].burstTime >> jobs[i].priority;
    }

    sort(jobs.begin(), jobs.end(), compareByArrival);

    vector<pair<int, int>> executionTimeline;
    calculateTimes(jobs, executionTimeline);

    cout << "\nJob scheduling based on Non-Preemptive Priority Scheduling:\n";
    printExecutionTimeline(executionTimeline);
    printResults(jobs);

    return 0;
}
