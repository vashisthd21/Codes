#include<iostream>
#include<queue>
#include<list>
#include<algorithm>
using namespace std;

void FIFO(int pages[], int n, int capacity) {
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
                q.pop();  
            }
            q.push(pages[i]);  
            pageFaults++;
        }
    }
    cout << "Page Faults in FIFO: " << pageFaults << endl;
}
void LRU(int pages[], int n, int capacity) {
    list<int> lruList;
    int pageFaults = 0;
    for (int i = 0; i < n; i++) {
        auto it = find(lruList.begin(), lruList.end(), pages[i]);

        if (it == lruList.end()) {  
            if (lruList.size() == capacity) {
                lruList.pop_back();  
            }
            lruList.push_front(pages[i]);  
            pageFaults++;
        } else {  
            lruList.erase(it); 
            lruList.push_front(pages[i]);  
        }
    }
    cout << "Page Faults in LRU: " << pageFaults << endl;
}
int predict(int pages[], vector<int>& frames, int n, int index) {
    int res = -1, farthest = index;
    for (int i = 0; i < frames.size(); i++) {
        int j;
        for (j = index; j < n; j++) {
            if (frames[i] == pages[j]) {
                if (j > farthest) {
                    farthest = j;
                    res = i;
                }
                break;
            }
        }
        if (j == n) return i;
    }
    return (res == -1) ? 0 : res;
}

void Optimal(int pages[], int n, int capacity) {
    vector<int> frames;
    int pageFaults = 0;
    for (int i = 0; i < n; i++) {
        auto it = find(frames.begin(), frames.end(), pages[i]);

        if (it == frames.end()) {
            if (frames.size() < capacity) {
                frames.push_back(pages[i]);
            } else {
                int j = predict(pages, frames, n, i + 1);
                frames[j] = pages[i];
            }
            pageFaults++;
        }
    }
    cout << "Page Faults in Optimal: " << pageFaults << endl;
}
int main() {
    int pages[] = {1,2,3,4,1,2,5,1,2,3,4,5};
    int n = sizeof(pages)/sizeof(pages[0]);
    int capacity = 4;
    FIFO(pages, n, capacity);
    LRU(pages, n, capacity);
    Optimal(pages, n, capacity);
    return 0;
}
