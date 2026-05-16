#include <bits/stdc++.h>
using namespace std;

int pageFaults(vector<int>& pages, int n, int capacity) {  
    unordered_set<int> s;  
    queue<int> indexes; 
    int page_faults = 0; 
    for (int i = 0; i < n; i++) { 
        if (s.size() < capacity) { 
            if (s.find(pages[i]) == s.end()) {  
                s.insert(pages[i]); 
                page_faults++; 
                indexes.push(pages[i]);
            } 
        } else { 
            if (s.find(pages[i]) == s.end()) {  
                int val = indexes.front();  
                indexes.pop();  
                s.erase(val); 
                s.insert(pages[i]); 
                indexes.push(pages[i]); 
                page_faults++; 
            } 
        } 
    } 
    return page_faults; 
} 

int main() { 
    int frames;
    cout << "Enter the number of frames in main memory: ";
    cin >> frames;
    
    vector<int> pages;
    cout << "Enter the page reference sequence (end with -1): ";
    int page;
    while (1) {
        cin >> page;
        if(page == -1)
            break;
        pages.push_back(page);
    }
    
    int numPageFaults = pageFaults(pages, pages.size(), frames);
    cout << "Number of page faults: " << numPageFaults << endl;

    double hitRatio = (pages.size() - numPageFaults) * 1.0 / pages.size();
    cout << "Hit ratio is: " << hitRatio << endl;

    return 0; 
}
