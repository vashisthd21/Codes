#include <stdio.h>
#include <stdlib.h>

// Structure for AVL tree nodes
struct AVLNode {
    int key;
    struct AVLNode* left;
    struct AVLNode* right;
    int height;
};

// Hash table size
#define TABLE_SIZE 10

// Structure for the hash table
struct HashTable {
    struct AVLNode* table[TABLE_SIZE];
};

// Function to create a new AVL tree node
struct AVLNode* createAVLNode(int key) {
    struct AVLNode* node = (struct AVLNode*)malloc(sizeof(struct AVLNode));
    node->key = key;
    node->left = NULL;
    node->right = NULL;
    node->height = 1; // New node is initially added at height 1
    return node;
}

// Function to get the height of the AVL tree
int height(struct AVLNode* node) {
    if (node == NULL)
        return 0;
    return node->height;
}

// Function to get the balance factor of the AVL node
int getBalance(struct AVLNode* node) {
    if (node == NULL)
        return 0;
    return height(node->left) - height(node->right);
}

// Right rotate the subtree rooted with y
struct AVLNode* rightRotate(struct AVLNode* y) {
    struct AVLNode* x = y->left;
    struct AVLNode* T2 = x->right;

    // Perform rotation
    x->right = y;
    y->left = T2;

    // Update heights
    y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));
    x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));

    // Return new root
    return x;
}

// Left rotate the subtree rooted with x
struct AVLNode* leftRotate(struct AVLNode* x) {
    struct AVLNode* y = x->right;
    struct AVLNode* T2 = y->left;

    // Perform rotation
    y->left = x;
    x->right = T2;

    // Update heights
    x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));
    y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));

    // Return new root
    return y;
}

// Insert a node into the AVL tree
struct AVLNode* insertAVL(struct AVLNode* node, int key) {
    // 1. Perform the normal BST insertion
    if (node == NULL)
        return createAVLNode(key);

    if (key < node->key)
        node->left = insertAVL(node->left, key);
    else if (key > node->key)
        node->right = insertAVL(node->right, key);
    else // Duplicate keys are not allowed in AVL tree
        return node;

    // 2. Update height of this ancestor node
    node->height = 1 + (height(node->left) > height(node->right) ? height(node->left) : height(node->right));

    // 3. Get the balance factor of this node to check if it is unbalanced
    int balance = getBalance(node);

    // If this node becomes unbalanced, then perform one of the four rotations

    // Left Left Case
    if (balance > 1 && key < node->left->key)
        return rightRotate(node);

    // Right Right Case
    if (balance < -1 && key > node->right->key)
        return leftRotate(node);

    // Left Right Case
    if (balance > 1 && key > node->left->key) {
        node->left = leftRotate(node->left);
        return rightRotate(node);
    }

    // Right Left Case
    if (balance < -1 && key < node->right->key) {
        node->right = rightRotate(node->right);
        return leftRotate(node);
    }

    // Return the (unchanged) node pointer
    return node;
}

// Hash function to calculate index for a given key
int hashFunction(int key) {
    return key % TABLE_SIZE; // Simple modulus-based hash function
}

// Initialize the hash table
struct HashTable* createHashTable() {
    struct HashTable* ht = (struct HashTable*)malloc(sizeof(struct HashTable));
    for (int i = 0; i < TABLE_SIZE; i++)
        ht->table[i] = NULL; // Initialize all AVL trees to NULL
    return ht;
}

// Insert key into the hash table (into the appropriate AVL tree)
void insert(struct HashTable* ht, int key) {
    int index = hashFunction(key);
    ht->table[index] = insertAVL(ht->table[index], key);
}

// Search for a key in the AVL tree
int searchAVL(struct AVLNode* root, int key) {
    if (root == NULL)
        return 0; // Key not found

    if (key == root->key)
    return 1; // Key found

    if (key < root->key)
        return searchAVL(root->left, key);
    else
        return searchAVL(root->right, key);
}

// Search for a key in the hash table
int search(struct HashTable* ht, int key) {
    int index = hashFunction(key);
    return searchAVL(ht->table[index], key);
}

// Function to print the AVL tree (inorder traversal)
void inorderAVL(struct AVLNode* root) {
    if (root != NULL) {
        inorderAVL(root->left);
        printf("%d ", root->key);
        inorderAVL(root->right);
    }
}

// Print the entire hash table with AVL trees
void printHashTable(struct HashTable* ht) {
    for (int i = 0; i < TABLE_SIZE; i++) {
        printf("Bucket %d: ", i);
        inorderAVL(ht->table[i]);
        printf("\n");
    }
}

int main() {
    struct HashTable* ht = createHashTable();

    // Insert keys into hash table
    insert(ht, 10);
    insert(ht, 20);
    insert(ht, 30);
    insert(ht, 25);
    insert(ht, 15);
    insert(ht, 35);

    // Print hash table
    printHashTable(ht);

    // Search for a key
    int key = 25;
    if (search(ht, key))
        printf("Key %d found in hash table\n", key);
    else
        printf("Key %d not found in hash table\n", key);

    return 0;
}