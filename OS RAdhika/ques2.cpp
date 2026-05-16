#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

struct Block {
    int start;
    int size;
    bool isFree;

    Block(int s, int sz) : start(s), size(sz), isFree(true) {}
};

vector<Block> memory = {
    Block(0, 50),
    Block(60, 100),
    Block(200, 25),
    Block(230, 80),
    Block(320, 45)
};

void showMemory() {
    cout << "\nCurrent Memory Blocks:\n";
    for (const auto& block : memory) {
        cout << "Start: " << block.start
             << ", Size: " << block.size
             << ", Status: " << (block.isFree ? "Free" : "Allocated") << "\n";
    }
}

// First Fit 
void firstFit(string fileName, int fileSize) {
    for (auto& block : memory) {
        if (block.isFree && block.size >= fileSize) {
            cout << "First Fit -> '" << fileName << "' allocated at block starting at " << block.start << "\n";
            block.isFree = false;
            return;
        }
    }
    cout << "First Fit -> Allocation failed for '" << fileName << "'\n";
}

// Best Fit
void bestFit(string fileName, int fileSize) {
    Block* best = nullptr;

    for (auto& block : memory) {
        if (block.isFree && block.size >= fileSize) {
            if (!best || block.size < best->size) {
                best = &block;
            }
        }
    }

    if (best) {
        cout << "Best Fit -> '" << fileName << "' allocated at block starting at " << best->start << "\n";
        best->isFree = false;
    } else {
        cout << "Best Fit -> Allocation failed for '" << fileName << "'\n";
    }
}

// Worst Fit 
void worstFit(string fileName, int fileSize) {
    Block* worst = nullptr;

    for (auto& block : memory) {
        if (block.isFree && block.size >= fileSize) {
            if (!worst || block.size > worst->size) {
                worst = &block;
            }
        }
    }

    if (worst) {
        cout << "Worst Fit -> '" << fileName << "' allocated at block starting at " << worst->start << "\n";
        worst->isFree = false;
    } else {
        cout << "Worst Fit -> Allocation failed for '" << fileName << "'\n";
    }
}

int main() {
    int choice, fileSize;
    string fileName;

    while (true) {
        cout << "\n===== Contiguous Allocation Menu =====\n";
        cout << "1. First Fit\n2. Best Fit\n3. Worst Fit\n4. Show Memory\n5. Exit\nEnter choice: ";
        cin >> choice;

        if (choice == 5) break;

        if (choice >= 1 && choice <= 3) {
            cout << "Enter File Name: ";
            cin >> fileName;
            cout << "Enter File Size: ";
            cin >> fileSize;
        }

        switch (choice) {
            case 1:
                firstFit(fileName, fileSize);
                break;
            case 2:
                bestFit(fileName, fileSize);
                break;
            case 3:
                worstFit(fileName, fileSize);
                break;
            case 4:
                showMemory();
                break;
            default:
                cout << "Invalid choice!\n";
        }
    }

    cout << "Program exited.\n";
    return 0;
}
