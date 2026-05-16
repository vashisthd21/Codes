#include <iostream>
#include <vector>
#include <list>
#include <unordered_map>
using namespace std;

int LRU(int frames, vector<int>& pages) {
    int pagefault = 0;
    unordered_map<int, list<int>::iterator> page_map;
    list<int> page_order;

    for (int i = 0; i < pages.size(); i++) {
        if (page_map.find(pages[i]) == page_map.end()) {
            if (page_order.size() == frames) {
                int lru_page = page_order.back();
                page_order.pop_back();
                page_map.erase(lru_page);
            }
            page_order.push_front(pages[i]);
            page_map[pages[i]] = page_order.begin();
            pagefault++;
        } else {
            page_order.erase(page_map[pages[i]]);
            page_order.push_front(pages[i]);
            page_map[pages[i]] = page_order.begin();
        }
    }
    return pagefault;
}

int main() {
    int frames, page;
    cout << "Enter number of frames: ";
    cin >> frames;
    cout << "Enter the reference string (end with -1): ";
    
    vector<int> pages;
    while (true) {
        cin >> page;
        if (page == -1)
            break;
        pages.push_back(page);
    }

    int pagefault = LRU(frames, pages);
    cout << "The number of page faults are: " << pagefault << endl;
    double hitratio = (1.0) * (pages.size() - pagefault) / pages.size();
    cout << "The hit ratio is: " << hitratio << endl;
    cout << "The miss ratio is: " << (1.0) * pagefault / pages.size() << endl;

    return 0;
}
