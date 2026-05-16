// #include<iostream>
// #include<vector>
// using namespace std;
// int bitPower(int a, int n) {
//     int ans = 1;
//     while (n > 0) {
//         if (n & 1) { // If last bit is 1
//             ans *= a;
//         }
//         a *= a;   // Square the base
//         n >>= 1;  // Shift right
//     }
//     return ans;
// }
// int main() {
//     int a, n;
//     cout << "Enter base and exponent: ";
//     cin >> a >> n;
//     cout << "Result: " << bitPower(a, n) << endl;
//     return 0;
// }
// unsigned int swapEndian(unsigned int a) {
//     return ((a >> 24) & 0xFF)       | // Byte 3 (78) to position 0
//            ((a >> 8)  & 0xFF00)     | // Byte 2 (56) to position 1
//            ((a << 8)  & 0xFF0000)   | // Byte 1 (34) to position 2
//            ((a << 24) & 0xFF000000);  // Byte 0 (12) to position 3
// }

// int main() {
//     unsigned int a = 0x12345678;
//     unsigned int result = swapEndian(a);
//     printf("%08x\n", result); // Outputs: 78563412
//     return 0;
// }

// int longestOnes(int n) {
//     int maxLen = 0;   // Max sequence length
//     int currLen = 0;  // Current 1s sequence
//     int prevLen = 0;  // Previous 1s sequence

//     while (n > 0) {
//         if (n & 1) { // Current bit is 1
//             currLen++;
//         } else { // Current bit is 0
//             // Max length if we flip this 0
//             maxLen = max(maxLen, prevLen + currLen + 1);
//             prevLen = currLen; // Store current for next 0
//             currLen = 0;       // Reset current
//         }
//         n >>= 1; // Move to next bit
//     }
//     // Check for trailing 1s (if last 0 flipped)
//     maxLen = max(maxLen, prevLen + currLen + 1);
//     return maxLen;
// }

// int main() {
//     int n = 25; // 11101
//     printf("%d\n", longestOnes(n)); // Outputs: 5 (11111)
//     return 0;
// }


// pair<int, int> findDuplicates(vector<int>& arr, int n) {
//     // Step 1: Find X ^ Y
//     int xorAll = 0;
//     for (int i = 0; i < n + 2; i++) {
//         xorAll ^= arr[i];
//     }
//     for (int i = 1; i <= n; i++) {
//         xorAll ^= i;
//     }
//     // xorAll = X ^ Y

//     // Step 2: Find a set bit in X ^ Y (rightmost)
//     int setBit = xorAll & ~(xorAll - 1); // Isolate rightmost 1

//     // Step 3: Partition and XOR
//     int x = 0, y = 0;
//     // XOR array elements
//     for (int i = 0; i < n + 2; i++) {
//         if (arr[i] & setBit) {
//             x ^= arr[i];
//         } else {
//             y ^= arr[i];
//         }
//     }
//     // XOR 1 to n
//     for (int i = 1; i <= n; i++) {
//         if (i & setBit) {
//             x ^= i;
//         } else {
//             y ^= i;
//         }
//     }
//     return {x, y}; // X and Y (order may vary)
// }

// int main() {
//     vector<int> arr = {1, 2, 3, 4, 2, 3};
//     int n = 4;
//     pair<int, int> result = findDuplicates(arr, n);
//     printf("Duplicates: %d, %d\n", result.first, result.second);
//     // Outputs: 2, 3 (or 3, 2)
//     return 0;
// }


// int insertBits(int M, int N, int i, int j) {
//     // Step 1: Create a mask to clear bits from i to j in M
//     int allOnes = ~0; // 1111...1111 (32 bits)
//     int leftMask = (1 << (j + 1)) - 1; // 1s up to j
//     int rightMask = (1 << i) - 1;      // 1s up to i-1
//     int mask = leftMask & ~rightMask;  // 1s from j to i, 0s elsewhere
//     M = M & ~mask;                     // Clear bits i to j in M

//     // Step 2: Shift N to align with position i
//     N = N << i;

//     // Step 3: Insert N into M
//     return M | N;
// }
// void printBinary(int num, int bits) {
//     for (int k = bits - 1; k >= 0; k--) {
//         printf("%d", (num >> k) & 1);
//     }
//     printf("\n");
// }

// int main() {
//     int M = 0b1000000000000000; // 1000 0000 0000 0000
//     int N = 0b10011;            // 10011
//     int i = 2, j = 6;
//     int result = insertBits(M, N, i, j);
//     printBinary(result, 16);    // Outputs: 1000000001001100
//     return 0;
// }



#include <iostream>
#include <queue>
#include <vector>
#include <string>
using namespace std;

// Huffman Tree Node
struct Node {
    char data;          // Character (or '$' for internal nodes)
    int freq;           // Frequency
    Node *left, *right;
    Node(char d, int f) {
        data = d;
        freq = f;
        left = right = nullptr;
    }
};

// Min-Heap Comparator
struct Compare {
    bool operator()(Node* a, Node* b) {
        return a->freq > b->freq; // Min-heap: smaller freq has priority
    }
};

// Print Huffman Codes
void printCodes(Node* root, string code) {
    if (!root) return;
    // Leaf node (character)
    if (root->data != '$') {
        cout << root->data << ": " << code << "\n";
    }
    // Traverse left (0) and right (1)
    printCodes(root->left, code + "0");
    printCodes(root->right, code + "1");
}

// Build Huffman Tree and Generate Codes
void huffmanCoding(vector<char>& chars, vector<int>& freqs, int n) {
    // Step 1: Create a min-heap of nodes
    priority_queue<Node*, vector<Node*>, Compare> minHeap;
    for (int i = 0; i < n; i++) {
        minHeap.push(new Node(chars[i], freqs[i]));
    }

    // Step 2: Build the Huffman Tree
    while (minHeap.size() > 1) {
        Node* left = minHeap.top(); minHeap.pop();  // Smallest
        Node* right = minHeap.top(); minHeap.pop(); // Second smallest
        // Create internal node with sum of frequencies
        Node* parent = new Node('$', left->freq + right->freq);
        parent->left = left;
        parent->right = right;
        minHeap.push(parent);
    }

    // Step 3: Root of Huffman Tree
    Node* root = minHeap.top();
    printCodes(root, "");
}

// Main function to test
int main() {
    vector<char> chars = {'A', 'B', 'C', 'D', 'E', 'F'};
    vector<int> freqs = {5, 9, 12, 13, 16, 45};
    int n = chars.size();
    cout << "Huffman Codes:\n";
    huffmanCoding(chars, freqs, n);
    return 0;
}