#include<iostream>
#include<queue>
#include<vector>
using namespace std;

void FIFO(const vector<int>& pages, int n, int capacity) {
    queue<int> q;
    int pageFaults = 0;
    bool found;
    for (int i = 0; i < n; i++) {
        found = false;
        queue<int> temp = q;

        while (!temp.empty()) {
            if (temp.front() == pages[i]) {
                found = true;
                break;
            }
            temp.pop();
        }

        if (!found) {
            if (q.size() == capacity) {
                q.pop();  // Remove the first page
            }
            q.push(pages[i]);  // Add the new page
            pageFaults++;
        }
    }
    cout << "Page Faults in FIFO: " << pageFaults << endl;
}

int main() {
    int n, capacity;
    cout << "Enter the number of frames: ";
    cin >> capacity;

    cout << "Enter the number of pages: ";
    cin >> n;

    vector<int> pages(n);
    cout << "Enter the page reference string: ";
    for (int i = 0; i < n; i++) {
        cin >> pages[i];
    }

    FIFO(pages, n, capacity);
    return 0;
}
