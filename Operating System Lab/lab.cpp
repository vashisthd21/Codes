#include <iostream>
#include <vector>
#include <algorithm> 
#include <iomanip>
#include <unordered_set>
#include<climits>
using namespace std;

struct Job {
    int id;
    int arrivalTime;
    int burstTime;
    int waitingTime;
    int turnAroundTime;
};

bool compareByArrival(const Job &a, const Job &b) {
    return a.arrivalTime < b.arrivalTime;
}

void calculateTimes(vector<Job> &jobs) {
    int currentTime = 0;
    for (auto &job : jobs) {
        if (currentTime < job.arrivalTime) {
            currentTime = job.arrivalTime;
        }
        job.waitingTime = currentTime - job.arrivalTime;
        job.turnAroundTime = job.waitingTime + job.burstTime;
        currentTime += job.burstTime;
    }
}

void printExecutionOrder(const vector<Job> &jobs) {
    cout << "\nOrder of execution of jobs: ";
    for (const auto &job : jobs) {
        cout << "Job" << job.id << " ";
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

void printExecution(const vector<int>& order) {
    cout << "Order of execution is : ";
    for (int num : order) {
        cout << "Job " << num << " ";
    }
    cout << endl;
}

void calculateTimeSJF(vector<Job> &jobs) {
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
            if (seen.find(job.id) == seen.end()) {
                order.push_back(job.id);
                seen.insert(job.id);  
            } 
        } else {
            currentTime++;
        }
    }
    printExecution(order);
}

void printResultsSJF(const vector<Job> &jobs) {
    cout << "\nJob\tArrival\tBurst\tWaiting\tTurnaround\n";
    for (const auto &job : jobs) {
        cout << "Job " << job.id << "\t" << job.arrivalTime << "\t" << job.burstTime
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
    calculateTimes(jobs);
    cout<<"\nJob scheduling based on First Come First Serve basis : "<<endl;
    printExecutionOrder(jobs);
    printResults(jobs);
    cout<<endl;
    cout<<"\nJob scheduling based on SJF basis : "<<endl;

    calculateTimeSJF(jobs);
    printResultsSJF(jobs);
    cout << endl;
    return 0;
}
