#include <iostream>
#include <vector>
#include <queue>
#include <iomanip>
using namespace std;

struct Job {
    int id;
    int arrivalTime;
    int burstTime;
    int remainingBurstTime;
    int waitingTime;
    int turnAroundTime;
};

void calculateTimes(vector<Job> &jobs, int quantum) {
    int currentTime = 0;
    int n = jobs.size();
    queue<Job*> readyQueue;
    vector<bool> completed(n, false);
    
    int completedCount = 0;

    while (completedCount < n) {
        for (int i = 0; i < n; i++) {
            if (jobs[i].arrivalTime <= currentTime && !completed[i]) {
                readyQueue.push(&jobs[i]);
                completed[i] = true;  // Mark as considered for queue
            }
        }

        if (!readyQueue.empty()) {
            Job* job = readyQueue.front();
            readyQueue.pop();

            if (job->remainingBurstTime <= quantum) {
                currentTime += job->remainingBurstTime;
                job->waitingTime = currentTime - job->arrivalTime - job->burstTime;
                job->turnAroundTime = job->waitingTime + job->burstTime;
                job->remainingBurstTime = 0;
                completedCount++;
            } else {
                currentTime += quantum;
                job->remainingBurstTime -= quantum;
                readyQueue.push(job);
            }
        } else {
            currentTime++;
        }
    }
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
    int n, quantum;
    cout << "Enter the number of jobs: ";
    cin >> n;

    vector<Job> jobs(n);
    for (int i = 0; i < n; i++) {
        jobs[i].id = i + 1;
        cout << "Enter arrival time and burst time for Job " << jobs[i].id << ": ";
        cin >> jobs[i].arrivalTime >> jobs[i].burstTime;
        jobs[i].remainingBurstTime = jobs[i].burstTime;
    }

    cout << "Enter time quantum for Round Robin scheduling: ";
    cin >> quantum;

    calculateTimes(jobs, quantum);
    cout << "\nJob scheduling based on Round Robin Scheduling: " << endl;
    printResults(jobs);
    cout << endl;
    return 0;
}
