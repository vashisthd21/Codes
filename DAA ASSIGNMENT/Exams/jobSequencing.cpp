#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// Structure to represent a job
struct Job {
    int id;        // Job ID
    int deadline;  // Job Deadline
    int profit;    // Job Profit
};

// Comparator function to sort jobs in decreasing order of profit
bool compare(Job a, Job b) {
    return a.profit > b.profit;  // Sort jobs by profit in descending order
}

// Function to perform job sequencing
void jobSequencing(vector<Job>& jobs, int n) {
    // Sort jobs based on profit
    sort(jobs.begin(), jobs.end(), compare);

    // Find the maximum deadline
    int maxDeadline = 0;
    for (int i = 0; i < n; i++) {
        if (jobs[i].deadline > maxDeadline) {
            maxDeadline = jobs[i].deadline;
        }
    }

    // Create an array to keep track of free time slots
    vector<int> slots(maxDeadline, -1); // -1 means slot is empty

    int totalProfit = 0;  // To store total profit
    vector<int> jobSequence;  // To store the sequence of jobs

    // Iterate over all jobs
    for (int i = 0; i < n; i++) {
        // Find a free slot for the current job, starting from its deadline
        for (int j = jobs[i].deadline - 1; j >= 0; j--) {
            if (slots[j] == -1) {  // If slot is empty
                slots[j] = i;  // Assign job to the slot
                totalProfit += jobs[i].profit;  // Add profit to total profit
                jobSequence.push_back(jobs[i].id);  // Add job ID to the sequence
                break;
            }
        }
    }

    // Output the result
    cout << "Total profit: " << totalProfit << endl;
    cout << "Jobs in sequence: ";
    for (int i = 0; i < jobSequence.size(); i++) {
        cout << jobSequence[i] << " ";
    }
    cout << endl;
}

int main() {
    int n;
    cout << "Enter the number of jobs: ";
    cin >> n;

    vector<Job> jobs(n);
    cout << "Enter job ID, deadline, and profit for each job:" << endl;
    for (int i = 0; i < n; i++) {
        cin >> jobs[i].id >> jobs[i].deadline >> jobs[i].profit;
    }

    jobSequencing(jobs, n);
    return 0;
}

/*
Pseudo Code : 
Function JOB_SEQUENCING(jobs):
    # Sort jobs in decreasing order of profit
    Sort jobs by profit in descending order
    
    # Find the maximum deadline to determine the number of time slots
    max_deadline = maximum deadline of all jobs
    
    # Initialize an array to keep track of the slots
    # `slot[i]` will store the job assigned to time slot `i`
    slot = array of size max_deadline, initialized to -1  # -1 means slot is free

    # Initialize the total profit to 0
    total_profit = 0

    # For each job in the sorted list
    for job in jobs:
        # Find a free slot for the job
        for j = min(max_deadline, job.deadline) - 1 to 0 (in reverse order):
            if slot[j] == -1:
                # Slot is free, assign the job to this slot
                slot[j] = job
                total_profit += job.profit
                break  # Move to the next job

    # Return the total profit and the sequence of jobs assigned
    return total_profit, slot

# Example usage:
jobs = [
    {id: 1, deadline: 4, profit: 20},
    {id: 2, deadline: 1, profit: 10},
    {id: 3, deadline: 1, profit: 40},
    {id: 4, deadline: 1, profit: 30},
    {id: 5, deadline: 3, profit: 50}
]
total_profit, assigned_jobs = JOB_SEQUENCING(jobs)
print("Total Profit: ", total_profit)
print("Jobs assigned: ", assigned_jobs)

Algorithm :
1. Sort jobs in decreasing order of profit.
2. Create an array `slots[]` of size `max_deadline` initialized to false (to represent empty slots).
3. Initialize total profit as 0.
4. For each job in sorted order:
    a. Find the latest available slot before its deadline.
    b. If an available slot is found:
        i. Assign the job to that slot.
        ii. Update the total profit.
5. Return the total profit and the sequence of jobs scheduled.
*/