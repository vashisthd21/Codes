#include <iostream>
#include <unordered_map>
#include <vector>

class AVLNode {
public:
    int key;
    int value;
    AVLNode* left;
    AVLNode* right;
    int height;

    AVLNode(int k, int v) : key(k), value(v), left(nullptr), right(nullptr), height(1) {}
};

class AVLTree {
private:
    AVLNode* root;

    int height(AVLNode* node) {
        return node ? node->height : 0;
    }

    int balanceFactor(AVLNode* node) {
        return height(node->left) - height(node->right);
    }

    AVLNode* rightRotate(AVLNode* y) {
        AVLNode* x = y->left;
        AVLNode* T2 = x->right;

        x->right = y;
        y->left = T2;

        y->height = std::max(height(y->left), height(y->right)) + 1;
        x->height = std::max(height(x->left), height(x->right)) + 1;

        return x;
    }

    AVLNode* leftRotate(AVLNode* x) {
        AVLNode* y = x->right;
        AVLNode* T2 = y->left;

        y->left = x;
        x->right = T2;

        x->height = std::max(height(x->left), height(x->right)) + 1;
        y->height = std::max(height(y->left), height(y->right)) + 1;

        return y;
    }

    AVLNode* insert(AVLNode* node, int key, int value) {
        if (!node) return new AVLNode(key, value);
        if (key < node->key)
            node->left = insert(node->left, key, value);
        else if (key > node->key)
            node->right = insert(node->right, key, value);
        else {
            node->value = value;  // Update value for existing key
            return node;
        }

        node->height = 1 + std::max(height(node->left), height(node->right));

        int balance = balanceFactor(node);
        
        if (balance > 1 && key < node->left->key)
            return rightRotate(node);
        if (balance < -1 && key > node->right->key)
            return leftRotate(node);
        if (balance > 1 && key > node->left->key) {
            node->left = leftRotate(node->left);
            return rightRotate(node);
        }
        if (balance < -1 && key < node->right->key) {
            node->right = rightRotate(node->right);
            return leftRotate(node);
        }

        return node;
    }

    AVLNode* searchByValue(AVLNode* node, int value) {
        if (!node) return nullptr;
        if (node->value == value) return node;

        AVLNode* foundNode = searchByValue(node->left, value);
        if (foundNode) return foundNode;

        return searchByValue(node->right, value);
    }

public:
    AVLTree() : root(nullptr) {}

    void insert(int key, int value) {
        root = insert(root, key, value);
    }

    AVLNode* searchByValue(int value) {
        return searchByValue(root, value);
    }
};

class AVLHashTree {
private:
    AVLTree avlTree;

public:
    void insert(int key, int value) {
        avlTree.insert(key, value);
    }

    AVLNode* searchByValue(int value) {
        return avlTree.searchByValue(value);
    }
};

int main() {
    AVLHashTree avlHashTree;

    avlHashTree.insert(10, 100);
    avlHashTree.insert(20, 200);
    avlHashTree.insert(30, 300);

    int searchValue = 200;
    AVLNode* foundNode = avlHashTree.searchByValue(searchValue);

    if (foundNode) {
        std::cout << "Found value " << searchValue << " with key " << foundNode->key << std::endl;
    } else {
        std::cout << "Value " << searchValue << " not found." << std::endl;
    }

    return 0;
}
