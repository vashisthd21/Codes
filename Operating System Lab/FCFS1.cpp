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
    int completionTime;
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
        job.completionTime = currentTime + job.burstTime;
        currentTime += job.burstTime;
    }
}

void printExecutionOrder(const vector<Job> &jobs) {
    cout << "\nOrder of execution of jobs: ";
    for (int i = 0; i < jobs.size(); i++) {
        if (i != jobs.size() - 1) {
            cout << "Job " << jobs[i].id << " -> ";
        } else {
            cout << "Job " << jobs[i].id << endl;
        }
    }
    cout << endl;
}

void printResults(const vector<Job> &jobs) {
    cout << "\nJob\tArrival\tBurst\tWaiting\tTurnaround\tCompletion\n";
    for (const auto &job : jobs) {
        cout << "Job" << job.id << "\t" << job.arrivalTime << "\t" << job.burstTime
             << "\t" << job.waitingTime << "\t" << job.turnAroundTime
             << "\t\t" << job.completionTime << endl;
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

bool isValidTime(int time) {
    return time >= 0;
}

int main() {
    int n;
    cout << "Enter the number of jobs: ";
    cin >> n;

    if (n <= 0) {
        cout << "Invalid number of jobs. Please enter a positive integer." << endl;
        return 1;
    }

    vector<Job> jobs(n);
    for (int i = 0; i < n; i++) {
        jobs[i].id = i + 1;

        do {
            cout << "Enter arrival time for Job " << jobs[i].id << ": ";
            cin >> jobs[i].arrivalTime;
            if (!isValidTime(jobs[i].arrivalTime)) {
                cout << "Arrival time must be non-negative. Please enter again." << endl;
            }
        } while (!isValidTime(jobs[i].arrivalTime));

        do {
            cout << "Enter burst time for Job " << jobs[i].id << ": ";
            cin >> jobs[i].burstTime;
            if (!isValidTime(jobs[i].burstTime)) {
                cout << "Burst time must be non-negative. Please enter again." << endl;
            }
        } while (!isValidTime(jobs[i].burstTime));
    }

    sort(jobs.begin(), jobs.end(), compareByArrival);
    calculateTimes(jobs);

    cout << "\nJob scheduling based on First Come First Serve basis: " << endl;
    printExecutionOrder(jobs);
    printResults(jobs);

    return 0;
}
