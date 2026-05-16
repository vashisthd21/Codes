#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// Activity structure to hold start and finish times
struct Activity {
    int start;
    int finish;
};

// Comparator function to sort activities by their finish time
bool compare(Activity a, Activity b) {
    return a.finish < b.finish;
}

// Function to solve the Activity Selection Problem
void activitySelection(vector<Activity>& activities) {
    // Sort activities by finish time
    sort(activities.begin(), activities.end(), compare);

    // The first activity is always selected
    int n = activities.size();
    cout << "Selected activities: " << endl;
    cout << "Activity 1: (" << activities[0].start << ", " << activities[0].finish << ")\n";

    // The last finish time
    int lastFinishTime = activities[0].finish;

    // Select the next activities
    for (int i = 1; i < n; i++) {
        if (activities[i].start >= lastFinishTime) {
            cout << "Activity " << i+1 << ": (" << activities[i].start << ", " << activities[i].finish << ")\n";
            lastFinishTime = activities[i].finish;  // Update lastFinishTime
        }
    }
}

int main() {
    // Input activities with start and finish times
    vector<Activity> activities = {{1, 3}, {2, 5}, {4, 6}, {6, 8}, {5, 7},
        {8, 9}, {3, 5}, {9, 10}, {1, 2}, {6, 7},
        {10, 11}, {8, 11}, {11, 12}, {4, 5}, {12, 14}};

    // Call the function to solve the problem
    activitySelection(activities);

    return 0;
}

/*
Pseudo code :
1. Sort the activities based on their finish times.
2. Initialize the list of selected activities.
3. Select the first activity .
4. For each subsequent activity:
    a. If the start time of the current activity is greater than or equal to the finish time of the last selected activity:
        i. Select the activity.
5. Output the selected activities.
*/