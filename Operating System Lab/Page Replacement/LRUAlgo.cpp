#include<iostream>
#include<list>
#include<algorithm>
#include<vector>
using namespace std;

int LRU(int pages[], int n, int capacity) {
    list<int> lruList;
    int pageFaults = 0;
    for (int i = 0; i < n; i++) {
        auto it = find(lruList.begin(), lruList.end(), pages[i]);

        if (it == lruList.end()) {
            if (lruList.size() == static_cast<size_t>(capacity)) {
                lruList.pop_back();
            }
            lruList.push_front(pages[i]);
            pageFaults++;
        } else {
            lruList.erase(it);
            lruList.push_front(pages[i]);
        }
    }
    return pageFaults;
}

int main() {
    int frames, page;
    cout << "Enter the number of frames: ";
    cin >> frames;
    cout << "Enter the reference string (end with -1): ";
    vector<int> pages;
    while (true) {
        cin >> page;
        if (page == -1)
            break;
        pages.push_back(page);
    }
    int pagefault = LRU(pages.data(), pages.size(), frames);
    cout << "Page Faults in LRU: " << pagefault << endl;
    return 0;
}
