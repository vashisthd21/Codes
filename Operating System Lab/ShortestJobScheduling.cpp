#include <iostream>
#include <unordered_set>
#include <vector>
#include <algorithm>
#include <iomanip>
#include <climits>
using namespace std;

class Job {
public:
    int jobId;
    int arrivalTime;
    int burstTime;
    int waitingTime;
    int turnAroundTime;
};

bool compareByArrival(const Job &a, const Job &b) {
    return a.arrivalTime < b.arrivalTime;
}

void printExecution(const vector<int>& order) {
    cout << "Order of execution is : ";
    for (int num : order) {
        cout << "Job " << num << " ";
    }
    cout << endl;
}

void calculateTime(vector<Job> &jobs) {
    int currentTime = 0;
    vector<bool> completed(jobs.size(), false);
    vector<int> order; 
    unordered_set<int> seen; 
    int completedCount = 0;
    int n = jobs.size();

    while (completedCount < n) {
        int index = -1;
        int minBurstTime = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (!completed[i] && jobs[i].arrivalTime <= currentTime && jobs[i].burstTime < minBurstTime) {
                minBurstTime = jobs[i].burstTime;
                index = i;
            }
        }
        if (index != -1) {
            Job &job = jobs[index];
            job.waitingTime = currentTime - job.arrivalTime;
            job.turnAroundTime = job.waitingTime + job.burstTime;
            currentTime += job.burstTime;
            completed[index] = true;
            completedCount++;
            if (seen.find(job.jobId) == seen.end()) {
                order.push_back(job.jobId);
                seen.insert(job.jobId);  
            } 
        } else {
            currentTime++;
        }
    }
    printExecution(order);
}

void printResults(const vector<Job> &jobs) {
    cout << "\nJob\tArrival\tBurst\tWaiting\tTurnaround\n";
    for (const auto &job : jobs) {
        cout << "Job " << job.jobId << "\t" << job.arrivalTime << "\t" << job.burstTime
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
    int n;  // Number of jobs
    cout << "Enter the total no of jobs: ";
    cin >> n;
    
    vector<Job> jobs(n);
    for (int i = 0; i < n; i++) {
        int arrivalTime, burstTime;
        cout << "Enter Arrival time & Burst time for job " << i + 1 << " : ";
        cin >> arrivalTime >> burstTime;
        
        jobs[i].jobId = i + 1;
        jobs[i].arrivalTime = arrivalTime;
        jobs[i].burstTime = burstTime;
    }
    
    sort(jobs.begin(), jobs.end(), compareByArrival);
    calculateTime(jobs);
    printResults(jobs);
    cout << endl;
    return 0;
}








