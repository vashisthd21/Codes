#include <iostream>
#include <vector>
#include <iomanip>
#include <climits>
using namespace std;

struct Job {
    int id;
    int arrivalTime;
    int burstTime;
    int remainingTime;
    int completionTime = 0;
    int waitingTime = 0;
    int turnAroundTime = 0;
};

void calculateTimes(vector<Job> &jobs, vector<int> &executionTimeline, int &idleTime) {
    int n = jobs.size();
    int completed = 0, currentTime = 0;
    idleTime = 0;

    while (completed < n) {
        int idx = -1;
        int minRemaining = INT_MAX;

        for (int i = 0; i < n; i++) {
            if (jobs[i].arrivalTime <= currentTime && jobs[i].remainingTime > 0) {
                if (jobs[i].remainingTime < minRemaining) {
                    minRemaining = jobs[i].remainingTime;
                    idx = i;
                }
            }
        }

        if (idx == -1) {
            executionTimeline.push_back(-1); // Idle
            currentTime++;
            idleTime++;
        } else {
            jobs[idx].remainingTime--;
            executionTimeline.push_back(jobs[idx].id);
            if (jobs[idx].remainingTime == 0) {
                jobs[idx].completionTime = currentTime + 1;
                jobs[idx].turnAroundTime = jobs[idx].completionTime - jobs[idx].arrivalTime;
                jobs[idx].waitingTime = jobs[idx].turnAroundTime - jobs[idx].burstTime;
                completed++;
            }
            currentTime++;
        }
    }
}

void printExecutionOrder(const vector<int> &executionTimeline) {
    cout << "\nExecution Timeline:\n";
    cout << "Time\tJob\n";
    cout << "----------------\n";

    for (int time = 0; time < executionTimeline.size(); ++time) {
        cout << time << "\t";
        if (executionTimeline[time] == -1)
            cout << "IDLE";
        else
            cout << "J" << executionTimeline[time];
        cout << "\n";
    }
}

void printResults(const vector<Job> &jobs, int idleTime, int totalTime) {
    double totalWaiting = 0, totalTurnaround = 0, totalBurst = 0;

    cout << "\nJob\tArrival\tBurst\tWaiting\tTurnaround\tCompletion\n";
    for (const auto &job : jobs) {
        cout << "J" << job.id << "\t" << job.arrivalTime << "\t" << job.burstTime
             << "\t" << job.waitingTime << "\t" << job.turnAroundTime
             << "\t\t" << job.completionTime << endl;

        totalWaiting += job.waitingTime;
        totalTurnaround += job.turnAroundTime;
        totalBurst += job.burstTime;
    }

    cout << fixed << setprecision(2);
    cout << "\nAverage Waiting Time: " << totalWaiting / jobs.size() << endl;
    cout << "Average Turnaround Time: " << totalTurnaround / jobs.size() << endl;
    cout << "CPU Utilization: " << (totalBurst / totalTime) * 100 << " %" << endl;
    cout << "CPU Idle Time: " << idleTime << " units\n";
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
        jobs[i].remainingTime = jobs[i].burstTime;
    }

    vector<int> executionTimeline;
    int idleTime = 0;

    calculateTimes(jobs, executionTimeline, idleTime);

    cout << "\nJob scheduling based on Shortest Remaining Time First (SRTF):\n";
    printExecutionOrder(executionTimeline);
    printResults(jobs, idleTime, executionTimeline.size());

    return 0;
}
