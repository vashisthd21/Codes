#include <iostream>
#include <vector>
#include <unordered_map>
using namespace std;

#define MAX_BLOCKS 100

bool freeBlocks[MAX_BLOCKS] = {false}; 

// ---------- Contiguous Allocation ----------
bool contiguousAllocation(string fileName, int start, int length) {
    if (start + length > MAX_BLOCKS)
        return false;

    for (int i = start; i < start + length; i++) {
        if (freeBlocks[i]) return false; 
    }

    for (int i = start; i < start + length; i++) {
        freeBlocks[i] = true;
    }

    cout << "Contiguous allocation successful for file '" << fileName << "' at blocks: ";
    for (int i = start; i < start + length; i++) cout << i << " ";
    cout << "\n";
    return true;
}

// ---------- Linked List Allocation ----------
struct Node {
    int block;
    Node* next;
};

unordered_map<string, Node*> fileMap;

bool linkedListAllocation(string fileName, vector<int> blocks) {
    Node* head = nullptr;
    Node* temp = nullptr;

    for (int blk : blocks) {
        if (freeBlocks[blk]) {
            cout << "Block " << blk << " already in use.\n";
            return false;
        }
    }

    for (int blk : blocks) {
        freeBlocks[blk] = true;
        Node* newNode = new Node{blk, nullptr};
        if (!head) {
            head = newNode;
            temp = head;
        } else {
            temp->next = newNode;
            temp = newNode;
        }
    }

    fileMap[fileName] = head;

    cout << "Linked List allocation successful for '" << fileName << "' at blocks: ";
    temp = head;
    while (temp) {
        cout << temp->block << " ";
        temp = temp->next;
    }
    cout << "\n";
    return true;
}

// ---------- Indexed Allocation ----------
struct IndexBlock {
    int index;
    vector<int> blocks;
};

unordered_map<string, IndexBlock> indexMap;

bool indexedAllocation(string fileName, int indexBlock, vector<int> dataBlocks) {
    if (freeBlocks[indexBlock]) {
        cout << "Index block already used.\n";
        return false;
    }

    for (int blk : dataBlocks) {
        if (freeBlocks[blk]) {
            cout << "Block " << blk << " already used.\n";
            return false;
        }
    }

    freeBlocks[indexBlock] = true;
    for (int blk : dataBlocks) freeBlocks[blk] = true;

    indexMap[fileName] = {indexBlock, dataBlocks};

    cout << "Indexed allocation successful for '" << fileName << "' using index block " << indexBlock << ": ";
    for (int blk : dataBlocks) cout << blk << " ";
    cout << "\n";
    return true;
}

int main() {
    int choice;
    cout << "===== File Storage Allocation System =====\n";

    while (true) {
        cout << "\n1. Contiguous Allocation\n2. Linked List Allocation\n3. Indexed Allocation\n4. Exit\nEnter your choice: ";
        cin >> choice;

        if (choice == 4) break;

        string fileName;
        cout << "Enter File Name: ";
        cin >> fileName;

        switch (choice) {
        case 1: {
            int start, length;
            cout << "Enter start block and length: ";
            cin >> start >> length;
            if (!contiguousAllocation(fileName, start, length))
                cout << "Contiguous allocation failed.\n";
            break;
        }
        case 2: {
            int n;
            cout << "Enter number of blocks: ";
            cin >> n;
            vector<int> blocks(n);
            cout << "Enter block numbers: ";
            for (int i = 0; i < n; i++) cin >> blocks[i];
            if (!linkedListAllocation(fileName, blocks))
                cout << "Linked list allocation failed.\n";
            break;
        }
        case 3: {
            int indexBlock, n;
            cout << "Enter index block: ";
            cin >> indexBlock;
            cout << "Enter number of data blocks: ";
            cin >> n;
            vector<int> dataBlocks(n);
            cout << "Enter data blocks: ";
            for (int i = 0; i < n; i++) cin >> dataBlocks[i];
            if (!indexedAllocation(fileName, indexBlock, dataBlocks))
                cout << "Indexed allocation failed.\n";
            break;
        }
        default:
            cout << "Invalid choice.\n";
        }
    }

    cout << "Program exited.\n";
    return 0;
}
