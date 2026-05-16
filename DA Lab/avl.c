// #include <stdio.h>
// #include <stdlib.h>

// typedef struct AVLNode {
//     int key;
//     int value;
//     struct AVLNode* left;
//     struct AVLNode* right;
//     int height;
// } AVLNode;

// typedef struct AVLTree {
//     AVLNode* root;
// } AVLTree;

// // Function prototypes
// AVLNode* createNode(int key, int value);
// int height(AVLNode* node);
// int balanceFactor(AVLNode* node);
// AVLNode* rightRotate(AVLNode* y);
// AVLNode* leftRotate(AVLNode* x);
// AVLNode* insert(AVLNode* node, int key, int value);
// AVLNode* searchByValue(AVLNode* node, int value);
// void insertAVLTree(AVLTree* tree, int key, int value);
// AVLNode* searchAVLTreeByValue(AVLTree* tree, int value);
// void freeTree(AVLNode* node);

// // Create a new AVL node
// AVLNode* createNode(int key, int value) {
//     AVLNode* node = (AVLNode*)malloc(sizeof(AVLNode));
//     node->key = key;
//     node->value = value;
//     node->left = NULL;
//     node->right = NULL;
//     node->height = 1; // New node is initially added at leaf
//     return node;
// }

// // Get the height of the node
// int height(AVLNode* node) {
//     return node ? node->height : 0;
// }

// // Get balance factor of the node
// int balanceFactor(AVLNode* node) {
//     return height(node->left) - height(node->right);
// }

// // Right rotate the subtree rooted with y
// AVLNode* rightRotate(AVLNode* y) {
//     AVLNode* x = y->left;
//     AVLNode* T2 = x->right;

//     x->right = y;
//     y->left = T2;

//     y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));
//     x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));

//     return x;
// }

// // Left rotate the subtree rooted with x
// AVLNode* leftRotate(AVLNode* x) {
//     AVLNode* y = x->right;
//     AVLNode* T2 = y->left;

//     y->left = x;
//     x->right = T2;

//     x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));
//     y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));

//     return y;
// }

// // Insert a key-value pair into the AVL tree
// AVLNode* insert(AVLNode* node, int key, int value) {
//     if (!node) return createNode(key, value);

//     if (key < node->key) {
//         node->left = insert(node->left, key, value);
//     } else if (key > node->key) {
//         node->right = insert(node->right, key, value);
//     } else {
//         node->value = value;  // Update the value if key already exists
//         return node;
//     }

//     node->height = 1 + (height(node->left) > height(node->right) ? height(node->left) : height(node->right));

//     // Balance the node
//     int balance = balanceFactor(node);

//     // Left Left
//     if (balance > 1 && key < node->left->key)
//         return rightRotate(node);
//     // Right Right
//     if (balance < -1 && key > node->right->key)
//         return leftRotate(node);
//     // Left Right
//     if (balance > 1 && key > node->left->key) {
//         node->left = leftRotate(node->left);
//         return rightRotate(node);
//     }
//     // Right Left
//     if (balance < -1 && key < node->right->key) {
//         node->right = rightRotate(node->right);
//         return leftRotate(node);
//     }

//     return node;
// }

// // Search for a node by its value
// AVLNode* searchByValue(AVLNode* node, int value) {
//     if (!node) return NULL;
//     if (node->value == value) return node;

//     AVLNode* foundNode = searchByValue(node->left, value);
//     if (foundNode) return foundNode;

//     return searchByValue(node->right, value);
// }

// // Insert a key-value pair into the AVL tree through the tree structure
// void insertAVLTree(AVLTree* tree, int key, int value) {
//     tree->root = insert(tree->root, key, value);
// }

// // Search for a value in the AVL tree
// AVLNode* searchAVLTreeByValue(AVLTree* tree, int value) {
//     return searchByValue(tree->root, value);
// }

// // Free the memory allocated for the AVL tree
// void freeTree(AVLNode* node) {
//     if (node) {
//         freeTree(node->left);
//         freeTree(node->right);
//         free(node);
//     }
// }

// // Main function to demonstrate functionality
// int main() {
//     AVLTree avlTree = {NULL};

//     insertAVLTree(&avlTree, 10, 100);
//     insertAVLTree(&avlTree, 20, 200);
//     insertAVLTree(&avlTree, 30, 300);

//     int searchValue = 200;
//     AVLNode* foundNode = searchAVLTreeByValue(&avlTree, searchValue);

//     if (foundNode) {
//         printf("Found value %d with key %d\n", searchValue, foundNode->key);
//     } else {
//         printf("Value %d not found.\n", searchValue);
//     }

//     // Clean up memory
//     freeTree(avlTree.root);

//     return 0;
// }
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define TABLE_SIZE 100 // Define size for the hash table

typedef struct AVLNode {
    int key;
    int value;
    struct AVLNode* left;
    struct AVLNode* right;
    int height;
} AVLNode;

typedef struct HashNode {
    int value;         // The value being stored
    int key;          // The corresponding key
    struct HashNode* next; // Pointer to the next hash node
} HashNode;

typedef struct HashTable {
    HashNode** table;
} HashTable;

// Function prototypes
AVLNode* createNode(int key, int value);
int height(AVLNode* node);
int balanceFactor(AVLNode* node);
AVLNode* rightRotate(AVLNode* y);
AVLNode* leftRotate(AVLNode* x);
AVLNode* insert(AVLNode* node, int key, int value);
void insertHashTable(HashTable* hashTable, int value, int key);
int searchHashTable(HashTable* hashTable, int value);
void insertAVLTree(AVLNode** root, HashTable* hashTable, int key, int value);
AVLNode* searchAVLTreeByValue(AVLNode* root, int value);
void freeTree(AVLNode* node);
void freeHashTable(HashTable* hashTable);

// Create a new AVL node
AVLNode* createNode(int key, int value) {
    AVLNode* node = (AVLNode*)malloc(sizeof(AVLNode));
    node->key = key;
    node->value = value;
    node->left = NULL;
    node->right = NULL;
    node->height = 1; // New node is initially added at leaf
    return node;
}

// Get the height of the node
int height(AVLNode* node) {
    return node ? node->height : 0;
}

// Get balance factor of the node
int balanceFactor(AVLNode* node) {
    return height(node->left) - height(node->right);
}

// Right rotate the subtree rooted with y
AVLNode* rightRotate(AVLNode* y) {
    AVLNode* x = y->left;
    AVLNode* T2 = x->right;

    x->right = y;
    y->left = T2;

    y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));
    x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));

    return x;
}

// Left rotate the subtree rooted with x
AVLNode* leftRotate(AVLNode* x) {
    AVLNode* y = x->right;
    AVLNode* T2 = y->left;

    y->left = x;
    x->right = T2;

    x->height = 1 + (height(x->left) > height(x->right) ? height(x->left) : height(x->right));
    y->height = 1 + (height(y->left) > height(y->right) ? height(y->left) : height(y->right));

    return y;
}

// Insert a key-value pair into the AVL tree
AVLNode* insert(AVLNode* node, int key, int value) {
    if (!node) return createNode(key, value);

    if (key < node->key) {
        node->left = insert(node->left, key, value);
    } else if (key > node->key) {
        node->right = insert(node->right, key, value);
    } else {
        node->value = value;  // Update the value if key already exists
        return node;
    }

    node->height = 1 + (height(node->left) > height(node->right) ? height(node->left) : height(node->right));

    // Balance the node
    int balance = balanceFactor(node);

    // Left Left
    if (balance > 1 && key < node->left->key)
        return rightRotate(node);
    // Right Right
    if (balance < -1 && key > node->right->key)
        return leftRotate(node);
    // Left Right
    if (balance > 1 && key > node->left->key) {
        node->left = leftRotate(node->left);
        return rightRotate(node);
    }
    // Right Left
    if (balance < -1 && key < node->right->key) {
        node->right = rightRotate(node->right);
        return leftRotate(node);
    }

    return node;
}

// Hash table functions
HashTable* createHashTable() {
    HashTable* hashTable = (HashTable*)malloc(sizeof(HashTable));
    hashTable->table = (HashNode**)malloc(sizeof(HashNode*) * TABLE_SIZE);
    for (int i = 0; i < TABLE_SIZE; i++) {
        hashTable->table[i] = NULL;
    }
    return hashTable;
}

unsigned int hashFunction(int value) {
    return value % TABLE_SIZE;
}

void insertHashTable(HashTable* hashTable, int value, int key) {
    unsigned int index = hashFunction(value);
    HashNode* newNode = (HashNode*)malloc(sizeof(HashNode));
    newNode->value = value;
    newNode->key = key;
    newNode->next = hashTable->table[index];
    hashTable->table[index] = newNode;
}

int searchHashTable(HashTable* hashTable, int value) {
    unsigned int index = hashFunction(value);
    HashNode* current = hashTable->table[index];
    while (current) {
        if (current->value == value) {
            return current->key; // Return the corresponding key
        }
        current = current->next;
    }
    return -1; // Not found
}

// Insert into both AVL Tree and Hash Table
void insertAVLTree(AVLNode** root, HashTable* hashTable, int key, int value) {
    *root = insert(*root, key, value);
    insertHashTable(hashTable, value, key);
}

// Free the memory allocated for the AVL tree
void freeTree(AVLNode* node) {
    if (node) {
        freeTree(node->left);
        freeTree(node->right);
        free(node);
    }
}

// Free the memory allocated for the hash table
void freeHashTable(HashTable* hashTable) {
    for (int i = 0; i < TABLE_SIZE; i++) {
        HashNode* current = hashTable->table[i];
        while (current) {
            HashNode* temp = current;
            current = current->next;
            free(temp);
        }
    }
    free(hashTable->table);
    free(hashTable);
}

// Main function to demonstrate functionality
int main() {
    AVLTree avlTree = {NULL};
    HashTable* hashTable = createHashTable();

    insertAVLTree(&avlTree.root, hashTable, 10, 100);
    insertAVLTree(&avlTree.root, hashTable, 20, 200);
    insertAVLTree(&avlTree.root, hashTable, 30, 300);

    int searchValue = 200;
    int foundKey = searchHashTable(hashTable, searchValue);

    if (foundKey != -1) {
        printf("Found value %d with key %d\n", searchValue, foundKey);
    } else {
        printf("Value %d not found.\n", searchValue);
    }

    // Clean up memory
    freeTree(avlTree.root);
    freeHashTable(hashTable);

    return 0;
}
