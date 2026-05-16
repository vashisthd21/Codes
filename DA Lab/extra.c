// #include <stdio.h>
// #include <stdlib.h>
// #include <time.h>  // For time measurement
// #define TABLE_SIZE 11

// typedef struct node {
//     int key;
//     struct node* left;
//     struct node* right;
//     int height;
// } node;

// typedef struct hashNode {
//     int key;
//     struct hashNode* next;
// } hashNode;

// // Hash Table: array of pointers to linked lists
// hashNode* hashTable[TABLE_SIZE];

// int hashFunction(int key) {
//     return key % TABLE_SIZE;
// }

// // Insert a key into the hash table (chaining)
// void insertToHashTable(int key) {
//     int index = hashFunction(key);

//     hashNode* newHashNode = (hashNode*)malloc(sizeof(hashNode));
//     newHashNode->key = key;
//     newHashNode->next = NULL;

//     if (hashTable[index] == NULL) {
//         hashTable[index] = newHashNode;
//     } else {
//         hashNode* temp = hashTable[index];
//         while (temp->next != NULL) {
//             temp = temp->next;
//         }
//         temp->next = newHashNode;
//     }
// }

// void inorderAndInsertToHashTable(node* root) {
//     if (root != NULL) {
//         inorderAndInsertToHashTable(root->left);
//         insertToHashTable(root->key);  // Insert key into hash table
//         inorderAndInsertToHashTable(root->right);
//     }
// }

// int height(node* n) {
//     if (n == NULL) {
//         return 0;
//     }
//     return n->height;
// }

// node* newNode(int key) {
//     node* n = (node*)malloc(sizeof(node));
//     n->key = key;
//     n->left = NULL;
//     n->right = NULL;
//     n->height = 1;
//     return n;
// }

// int max(int a, int b) {
//     return (a > b) ? a : b;
// }

// node* rightRotate(node* y) {
//     node* x = y->left;
//     node* T2 = x->right;

//     x->right = y;
//     y->left = T2;

//     y->height = max(height(y->left), height(y->right)) + 1;
//     x->height = max(height(x->left), height(x->right)) + 1;

//     return x;
// }

// node* leftRotate(node* y) {
//     node* x = y->right;
//     node* T2 = x->left;

//     x->left = y;
//     y->right = T2;

//     y->height = max(height(y->left), height(y->right)) + 1;
//     x->height = max(height(x->left), height(x->right)) + 1;

//     return x;
// }

// int getBalance(node* n) {
//     if (n == NULL) {
//         return 0;
//     }
//     return height(n->left) - height(n->right);
// }

// node* insert(node* node, int key) {
//     if (node == NULL) {
//         return newNode(key);
//     }
//     if (key < node->key) {
//         node->left = insert(node->left, key);
//     } else if (key > node->key) {
//         node->right = insert(node->right, key);
//     } else {
//         return node;
//     }

//     node->height = 1 + max(height(node->left), height(node->right));

//     int balance = getBalance(node);

//     if (balance > 1 && key < node->left->key) {
//         return rightRotate(node);
//     }

//     if (balance < -1 && key > node->right->key) {
//         return leftRotate(node);
//     }

//     if (balance > 1 && key > node->left->key) {
//         node->left = leftRotate(node->left);
//         return rightRotate(node);
//     }

//     if (balance < -1 && key < node->right->key) {
//         node->right = rightRotate(node->right);
//         return leftRotate(node);
//     }

//     return node;
// }

// void inorder(node* root) {
//     if (root != NULL) {
//         inorder(root->left);
//         printf("%d ", root->key);
//         inorder(root->right);
//     }
// }

// void printHashTable() {
//     for (int i = 0; i < TABLE_SIZE; i++) {
//         printf("Bucket %d: ", i);
//         hashNode* temp = hashTable[i];
//         while (temp != NULL) {
//             printf("%d -> ", temp->key);
//             temp = temp->next;
//         }
//         printf("NULL\n");
//     }
// }

// // Function to test insertion for different node counts
// void testInsertion(int numNodes) {
//     node* root = NULL;
//     clock_t start, end;
//     double time_taken;

//     printf("\nInserting %d nodes into AVL tree...\n", numNodes);

//     // Measure insertion into AVL tree
//     start = clock();
//     for (int i = 1; i <= numNodes; i++) {
//         root = insert(root, i);
//     }
//     end = clock();
//     time_taken = ((double)(end - start)) / CLOCKS_PER_SEC;
//     printf("Time taken to insert %d nodes into AVL tree: %.10f seconds\n", numNodes, time_taken);

//     // Measure insertion into hash table
//     start = clock();
//     inorderAndInsertToHashTable(root);
//     end = clock();
//     time_taken = ((double)(end - start)) / CLOCKS_PER_SEC;
//     printf("Time taken to insert %d nodes into hash table: %.10f seconds\n", numNodes, time_taken);

//     // Optional: Print AVL tree and hash table (comment out if not needed)
//     // printf("Inorder traversal of AVL tree:\n");
//     // inorder(root);
//     // printf("\nHash table after inserting %d nodes:\n", numNodes);
//     // printHashTable();
// }

// int main(void) {
//     // Test with 100, 200, 300, 400, and 500 nodes
//     testInsertion(100);
//     testInsertion(200);
//     testInsertion(300);
//     testInsertion(400);
//     testInsertion(500);

//     return 0;
// }
#include <stdio.h>
#include <stdlib.h>
#include <time.h>  // For time measurement
#define TABLE_SIZE 11

typedef struct node {
    int key;
    struct node* left;
    struct node* right;
    int height;
} node;

typedef struct hashNode {
    int key;
    struct hashNode* next;
} hashNode;

// Hash Table: array of pointers to linked lists
hashNode* hashTable[TABLE_SIZE];

int hashFunction(int key) {
    return key % TABLE_SIZE;
}

// Insert a key into the hash table (chaining)
void insertToHashTable(int key) {
    int index = hashFunction(key);

    hashNode* newHashNode = (hashNode*)malloc(sizeof(hashNode));
    newHashNode->key = key;
    newHashNode->next = NULL;

    if (hashTable[index] == NULL) {
        hashTable[index] = newHashNode;
    } else {
        hashNode* temp = hashTable[index];
        while (temp->next != NULL) {
            temp = temp->next;
        }
        temp->next = newHashNode;
    }
}

void inorderAndInsertToHashTable(node* root) {
    if (root != NULL) {
        inorderAndInsertToHashTable(root->left);
        insertToHashTable(root->key);  // Insert key into hash table
        inorderAndInsertToHashTable(root->right);
    }
}

int height(node* n) {
    if (n == NULL) {
        return 0;
    }
    return n->height;
}

node* newNode(int key) {
    node* n = (node*)malloc(sizeof(node));
    n->key = key;
    n->left = NULL;
    n->right = NULL;
    n->height = 1;
    return n;
}

int max(int a, int b) {
    return (a > b) ? a : b;
}

node* rightRotate(node* y) {
    node* x = y->left;
    node* T2 = x->right;

    x->right = y;
    y->left = T2;

    y->height = max(height(y->left), height(y->right)) + 1;
    x->height = max(height(x->left), height(x->right)) + 1;

    return x;
}

node* leftRotate(node* y) {
    node* x = y->right;
    node* T2 = x->left;

    x->left = y;
    y->right = T2;

    y->height = max(height(y->left), height(y->right)) + 1;
    x->height = max(height(x->left), height(x->right)) + 1;

    return x;
}

int getBalance(node* n) {
    if (n == NULL) {
        return 0;
    }
    return height(n->left) - height(n->right);
}

node* insert(node* node, int key) {
    if (node == NULL) {
        return newNode(key);
    }
    if (key < node->key) {
        node->left = insert(node->left, key);
    } else if (key > node->key) {
        node->right = insert(node->right, key);
    } else {
        return node;
    }

    node->height = 1 + max(height(node->left), height(node->right));

    int balance = getBalance(node);

    if (balance > 1 && key < node->left->key) {
        return rightRotate(node);
    }

    if (balance < -1 && key > node->right->key) {
        return leftRotate(node);
    }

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

// Function to delete a node in the AVL tree
node* minValueNode(node* root) {
    node* current = root;
    while (current->left != NULL) {
        current = current->left;
    }
    return current;
}

node* deleteNode(node* root, int key) {
    if (root == NULL) return root;

    if (key < root->key)
        root->left = deleteNode(root->left, key);
    else if (key > root->key)
        root->right = deleteNode(root->right, key);
    else {
        if ((root->left == NULL) || (root->right == NULL)) {
            node* temp = root->left ? root->left : root->right;
            if (temp == NULL) {
                temp = root;
                root = NULL;
            } else
                *root = *temp;
            free(temp);
        } else {
            node* temp = minValueNode(root->right);
            root->key = temp->key;
            root->right = deleteNode(root->right, temp->key);
        }
    }

    if (root == NULL) return root;

    root->height = 1 + max(height(root->left), height(root->right));
    int balance = getBalance(root);

    if (balance > 1 && getBalance(root->left) >= 0)
        return rightRotate(root);

    if (balance > 1 && getBalance(root->left) < 0) {
        root->left = leftRotate(root->left);
        return rightRotate(root);
    }

    if (balance < -1 && getBalance(root->right) <= 0)
        return leftRotate(root);

    if (balance < -1 && getBalance(root->right) > 0) {
        root->right = rightRotate(root->right);
        return leftRotate(root);
    }

    return root;
}

void inorder(node* root) {
    if (root != NULL) {
        inorder(root->left);
        printf("%d ", root->key);
        inorder(root->right);
    }
}

void printHashTable() {
    for (int i = 0; i < TABLE_SIZE; i++) {
        printf("Bucket %d: ", i);
        hashNode* temp = hashTable[i];
        while (temp != NULL) {
            printf("%d -> ", temp->key);
            temp = temp->next;
        }
        printf("NULL\n");
    }
}

// Helper function to perform insertion and deletion based on percentages
void performOperations(node** root, int totalNodes, int deletePercent, int insertPercent) {
    int nodesToDelete = (deletePercent * totalNodes) / 100;
    int nodesToInsert = (insertPercent * totalNodes) / 100;

    // Delete the first nodesToDelete nodes
    for (int i = 1; i <= nodesToDelete; i++) {
        *root = deleteNode(*root, i);
    }

    // Insert new nodes
    for (int i = totalNodes + 1; i <= totalNodes + nodesToInsert; i++) {
        *root = insert(*root, i);
    }
}
// Function to test insertion for different node counts
void testInsertion(int numNodes) {
    node* root = NULL;
   clock_t start, end;
    double time_taken;

    printf("\nInserting %d nodes into AVL tree...\n", numNodes);

    // Measure insertion into AVL tree
    start = clock();
    for (int i = 1; i <= numNodes; i++) {
        root = insert(root, i);
    }
    end = clock();
    time_taken = ((double)(end - start)) / CLOCKS_PER_SEC;
    printf("Time taken to insert %d nodes into AVL tree: %f seconds\n", numNodes, time_taken);

    // Measure insertion into hash table
    start = clock();
    inorderAndInsertToHashTable(root);
    end = clock();
    time_taken = ((double)(end - start)) / CLOCKS_PER_SEC;
    printf("Time taken to insert %d nodes into hash table: %f seconds\n", numNodes, time_taken);
}
// Function to test different percentages of insertions and deletions
void testInsertionAndDeletion(int numNodes) {
    node* root = NULL;
    clock_t start, end;
    double time_taken;

    // Insert all nodes initially
    printf("\nInserting %d nodes into AVL tree...\n", numNodes);
    for (int i = 1; i <= numNodes; i++) {
        root = insert(root, i);
    }

    // Test different delete and insert percentages
    int deleteInsertPairs[][2] = {
        {50, 50},  // 50% delete, 50% insert
        {30, 70},  // 30% delete, 70% insert
        {70, 30},  // 70% delete, 30% insert
        {20, 80},  // 20% delete, 80% insert
        {40, 60},  // 40% delete, 60% insert
    };

    for (int i = 0; i < 5; i++) {
        int deletePercent = deleteInsertPairs[i][0];
        int insertPercent = deleteInsertPairs[i][1];

        printf("\nPerforming %d%% deletion and %d%% insertion...\n", deletePercent, insertPercent);

        // Measure time for performing operations
        start = clock();
        performOperations(&root, numNodes, deletePercent, insertPercent);
        end = clock();
        time_taken = ((double)(end - start)) / CLOCKS_PER_SEC;
        printf("Time taken: %f seconds\n", time_taken);
    }
}

int main(void) {
    testInsertion(100);
    testInsertion(200);
    testInsertion(300);
    testInsertion(400);
    testInsertion(500);
    // Test with 100, 200, 300, 400, and 500 nodes
    testInsertionAndDeletion(100);
    testInsertionAndDeletion(200);
    testInsertionAndDeletion(300);
    testInsertionAndDeletion(400);
    testInsertionAndDeletion(500);

    return 0;
}