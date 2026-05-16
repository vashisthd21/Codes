#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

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
    int frames, page;
    cout << "Enter the number of frames: ";
    cin >> frames;
    vector<int> pages;
    cout << "Enter the page reference string (end with -1): ";
    while (true) {
        cin >> page;
        if (page == -1) break;
        pages.push_back(page);
    }
    int n = pages.size();
    Optimal(pages.data(), n, frames);
    return 0;
}
