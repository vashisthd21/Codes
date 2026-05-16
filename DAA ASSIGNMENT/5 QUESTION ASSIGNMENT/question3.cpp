#include <iostream>
using namespace std;

// Define a node for the Binary Search Tree
struct Node {
   int data;
   Node* left;
   Node* right;
   Node(int val) : data(val), left(nullptr), right(nullptr) {}
};

// Function to insert a new node into the BST
Node* insert(Node* root, int key) {
   if (root == nullptr) {
       return new Node(key);
   }
   if (key < root->data) {
       root->left = insert(root->left, key);
   } else if (key > root->data) {
       root->right = insert(root->right, key);
   }
   return root;
}

// Function to search for a node in the BST
bool search(Node* root, int key) {
   if (root == nullptr) {
       return false;
   }
   if (root->data == key) {
       return true;
   } else if (key < root->data) {
       return search(root->left, key);
   } else {
       return search(root->right, key);
   }
}

// Function to find the minimum value node in the BST
Node* findMin(Node* root) {
   while (root->left != nullptr) {
       root = root->left;
   }
   return root;
}

// Function to delete a node from the BST
Node* deleteNode(Node* root, int key) {
   if (root == nullptr) {
       return root;
   }
   if (key < root->data) {
       root->left = deleteNode(root->left, key);
   } else if (key > root->data) {
       root->right = deleteNode(root->right, key);
   } else {
       if (root->left == nullptr) {
           Node* temp = root->right;
           delete root;
           return temp;
       } else if (root->right == nullptr) {
           Node* temp = root->left;
           delete root;
           return temp;
       }
       Node* temp = findMin(root->right);
       root->data = temp->data;
       root->right = deleteNode(root->right, temp->data);
   }
   return root;
}

// Function for in-order traversal of the BST
void inorderTraversal(Node* root) {
   if (root == nullptr) {
       return;
   }
   inorderTraversal(root->left);
   cout << root->data << " ";
   inorderTraversal(root->right);
}

int main() {
   Node* root = nullptr;
  
   // Insert nodes
   root = insert(root, 10);
   insert(root, 33);
   insert(root, 24);
   insert(root, 98);
   insert(root, 75);
   insert(root, 112);
   insert(root, 56);

   // In-order traversal of the BST
   cout << "In-order traversal: ";
   inorderTraversal(root);
   cout << endl;

   // Search for a node
   int key = 40;
   if (search(root, key)) {
       cout << key << " is present in the BST." << endl;
   } else {
       cout << key << " is not present in the BST." << endl;
   }

   // Delete a node
   root = deleteNode(root, 98);
   cout << "In-order traversal after deletion 98 : ";
   inorderTraversal(root);
   cout << endl;

   return 0;
}
