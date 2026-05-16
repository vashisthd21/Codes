#include<iostream>
#include<list>
#include<algorithm>
using namespace std;

void LRU(int pages[], int n, int capacity) {
    list<int> lruList;
    int pageFaults = 0;
    for (int i = 0; i < n; i++) {
        auto it = find(lruList.begin(), lruList.end(), pages[i]);

        if (it == lruList.end()) {  // Page not found
            if (lruList.size() == capacity) {
                lruList.pop_back();  // Remove least recently used page
            }
            lruList.push_front(pages[i]);  // Add new page
            pageFaults++;
        } else {  // Page found
            lruList.erase(it);  // Remove the page from current position
            lruList.push_front(pages[i]);  // Move it to the front
        }
    }
    cout << "Page Faults in LRU: " << pageFaults << endl;
}

int main() {
    int pages[] = {7, 0, 1, 2, 0, 3, 0, 4, 2, 3, 0, 3, 2};
    int n = sizeof(pages)/sizeof(pages[0]);
    int capacity = 4;
    LRU(pages, n, capacity);
    return 0;
}
