#include <bits/stdc++.h>
#include <iostream>
using namespace std;

class Node {
public:
    char c;      
    int freq;    
    Node *l, *r; 

    Node(char ch, int f) {
        freq = f;
        c = ch;
        l = r = nullptr;
    }
};

class comp {
public:
    bool operator()(Node* a, Node* b) {
        return a->freq > b->freq; 
    }
};

Node* build(string give) {
    unordered_map<char, int> mp;
    
    for (char c : give) {
        mp[c]++;
    }

    priority_queue<Node*, vector<Node*>, comp> pq;

    for (auto p : mp) {
        pq.push(new Node(p.first, p.second));
    }

    while (pq.size() != 1) {
        Node* left = pq.top(); pq.pop();
        Node* right = pq.top(); pq.pop();

        Node* root = new Node('\0', left->freq + right->freq);
        root->l = left;
        root->r = right;

        pq.push(root);
    }

    return pq.top();
}

void traverse(unordered_map<char, string>& mpu, string s, Node* root) {
    if (!root) return;

    if (!root->l && !root->r) {
        mpu[root->c] = s;
    }

    // Recursively traverse left and right 
    traverse(mpu, s + "0", root->l);
    traverse(mpu, s + "1", root->r);
}

// Function to generate Huffman codes from the Huffman tree
unordered_map<char, string> ret(Node* root) {
    unordered_map<char, string> mpu;
    traverse(mpu, "", root);  
    return mpu;
}

int main() {
    // Test case 1
    string str;
    cout << "Enter the string: ";
    cin >> str;

    // Build Huffman tree and generate Huffman codes
    Node* root = build(str);
    unordered_map<char, string> huffmanCodes = ret(root);

    // Output the Huffman codes
    cout << "Huffman Codes:\n";
    for (auto it : huffmanCodes) {
        cout << it.first << " : " << it.second << endl;
    }

    // Test case 2 (if you want to add more test cases, you can call build and ret again)
    // Another test string
    string str2 = "this is an example for huffman encoding";
    cout << "\nTest case 2 (Huffman encoding for a different string):\n";
    Node* root2 = build(str2);
    unordered_map<char, string> huffmanCodes2 = ret(root2);
    cout << "Huffman Codes for second string:\n";
    for (auto it : huffmanCodes2) {
        cout << it.first << " : " << it.second << endl;
    }

    return 0;
}
