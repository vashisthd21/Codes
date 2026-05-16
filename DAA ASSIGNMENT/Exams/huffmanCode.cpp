#include <iostream>
#include <vector>
#include <queue>
#include <unordered_map>
#include <string>
using namespace std;

struct Node {
    char symbol;
    int frequency;
    Node* left;
    Node* right;

    Node(char s, int f) : symbol(s), frequency(f), left(nullptr), right(nullptr) {}
};

struct CompareNode {
    bool operator()(Node* left, Node* right) {
        return left->frequency > right->frequency;
    }
};

void generateHuffmanCodes(Node* root, string code, unordered_map<char, string>& huffmanCode) {
    if (!root) return;

    // If this is a leaf node, store the code
    if (!root->left && !root->right) {
        huffmanCode[root->symbol] = code;
    }

    // Traverse left and right subtrees
    generateHuffmanCodes(root->left, code + "0", huffmanCode);
    generateHuffmanCodes(root->right, code + "1", huffmanCode);
}

void huffmanCoding(vector<pair<char, int>>& symbols) {
    // Create a priority queue (min-heap)
    priority_queue<Node*, vector<Node*>, CompareNode> minHeap;

    // Insert all symbols and their frequencies into the heap
    for (auto& symbol : symbols) {
        minHeap.push(new Node(symbol.first, symbol.second));
    }

    // Build the Huffman Tree
    while (minHeap.size() > 1) {
        Node* left = minHeap.top(); minHeap.pop();
        Node* right = minHeap.top(); minHeap.pop();

        // Create a new node with the sum of the frequencies
        Node* newNode = new Node('\0', left->frequency + right->frequency);
        newNode->left = left;
        newNode->right = right;

        minHeap.push(newNode);
    }

    // The remaining node is the root of the Huffman Tree
    Node* root = minHeap.top();

    // Generate Huffman Codes
    unordered_map<char, string> huffmanCode;
    generateHuffmanCodes(root, "", huffmanCode);

    // Output the Huffman Codes
    cout << "Huffman Codes: \n";
    for (auto& code : huffmanCode) {
        cout << code.first << ": " << code.second << endl;
    }
}

int main() {
    vector<pair<char, int>> symbols = {
        {'A', 5}, {'B', 9}, {'C', 12}, {'D', 13}, {'E', 16}, {'F', 45}
    };

    huffmanCoding(symbols);

    return 0;
}

/*
Pseudo Code :
1. Create a priority queue (min-heap) and insert all symbols with their frequencies.
2. While there is more than one node in the queue:
    a. Remove the two nodes with the lowest frequencies.
    b. Create a new node with these two nodes as children and the sum of their frequencies as the frequency.
    c. Insert the new node back into the priority queue.
3. The last remaining node is the root of the Huffman tree.
4. Assign codes by traversing the tree:
    - Move left: Add '0' to the code.
    - Move right: Add '1' to the code.
5. Output the generated codes for each symbol.
*/