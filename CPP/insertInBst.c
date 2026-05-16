#include<stdio.h>
#include<stdlib.h>
typedef struct node{
    int data;
    struct node* right;
    struct node* left;
}node;
node* createNode(int data){
    node* newNode = (node*)malloc(sizeof(node));
    newNode-> data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}
node* insertNode(node* root, int data)
{
    if (root == NULL) { // If the tree is empty, return a
                           // new node
        return createNode(data);
    }

    // Otherwise, recur down the tree
    if (data < root->data) {
        // printf("%d ",data);
        root->left = insertNode(root->left, data);
    }
    else if (data > root->data) {
        // printf("%d ",data);
        root->right = insertNode(root->right, data);
        
    }

    // return the (unchanged) node pointer
    return root;
}
void inorderTraversal(node* root)
{
    node* head = root;
    if(head!= NULL) {
        inorderTraversal(root->left);
        printf("%d ",root->data);
        inorderTraversal(root->right);
    }
}
node* minValueNode(node* root)
{
    node* head = root;
    // loop down to find the leftmost leaf
    while (head && head->left != NULL) {
        head = head->left;
    }
    return head;
}
node* deleteNode(node* root, int data)
{
    if (root == NULL)
        return root;

    // If the data to be deleted is smaller than the root's
    // data, then it lies in the left subtree
    if (data < root->data) {
        root->left = deleteNode(root->left, data);
    }
    // If the data to be deleted is greater than the root's
    // data, then it lies in the right subtree
    else if (data > root->data) {
        root->right = deleteNode(root->right, data);
    }
    // if data is same as root's data, then This is the node
    // to be deleted
    else {
        // node with only one child or no child
        if (root->left == NULL) {
            node* temp = root->right;
            free(root);
            return temp;
        }
        else if (root->right == NULL) {
            node* temp = root->left;
            free(root);
            return temp;
        }

        // node with two children: Get the inorder successor
        // (smallest in the right subtree)
        node* temp = minValueNode(root->right);

        // Copy the inorder successor's content to this node
        root->data = temp->data;

        // Delete the inorder successor
        root->right = deleteNode(root->right, temp->data);
    }
    return root;
}
 
int main()
{

    node* root = NULL;
    // create a BST
    root = insertNode(root, 50);
    root = insertNode(root, 30);
    root = insertNode(root, 20);
    root = insertNode(root, 40);
    root = insertNode(root, 70);
    root = insertNode(root, 60);
    root = insertNode(root, 80);

    // Print the inorder traversal of a BST
    printf("Inorder traversal of the given Binary Search "
            "Tree is: ");
    inorderTraversal(root);
    deleteNode(root,60);
    printf("\nAfter deleting 60 : ");
    inorderTraversal(root);
    // cout << endl;

    // delete a node in BST
    // root = deleteNode(root, 20);
    // cout << "After deletion of 20: ";
    // inorderTraversal(root);
    // cout << endl;

    // // Insert a node in BST
    // root = insertNode(root, 25);
    // cout << "After insertion of 25: ";
    // inorderTraversal(root);
    // cout << endl;

    // // Search a key in BST
    // Node* found = searchNode(root, 25);

    // // check if the key is found or not
    // if (found != nullptr) {
    //     cout << "Node 25 found in the BST." << endl;
    // }
    // else {
    //     cout << "Node 25 not found in the BST." << endl;
    // }

    return 0;
}