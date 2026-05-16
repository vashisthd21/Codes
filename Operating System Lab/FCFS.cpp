#include <iostream>
#include <vector>
#include <algorithm> 
#include <iomanip>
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
    return 0;
}
