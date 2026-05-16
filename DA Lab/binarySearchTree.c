#include<stdio.h>
#include<stdlib.h>
typedef struct node{
    int data;
    struct node *left,*right;
}node;
node* createNode(int data){
    node* newNode = (node*)malloc(sizeof(node));
    newNode->data = data;
    newNode->left = newNode->right = NULL;
    return newNode;
}
node* insertBST(node* root, int data){
    if(root == NULL){
        root = createNode(data);
        return root;
    }
    if(data < root->data){
        root->left = insertBST(root->left,data);
        return root;
    }
    else if (data > root->data){
        root->right = insertBST(root->right,data);
        return root;
    }
    return root;
}
node* minValueNode(node* root){
    node* temp = root;
    while(temp->left != NULL){
        temp = temp->left;
    }
    return temp;
}
node* deleteNode(node* root,int data){
    if(root == NULL){
        return root;
    }
    if(data < root->data){
        root->left = deleteNode(root->left,data);
    }
    else if(data > root->data){
        root->right = deleteNode(root->right,data);
    }
    else{
        //0 child (Both NULL)
        if(root->left == NULL && root->right == NULL){
            free(root);
            return NULL;
        }
        //only left child is present
        else if(root->left!= NULL && root->right == NULL){
            node* temp = root->left;
            free(root);
            return temp;
        }
        //only right child is present
        else if(root->left== NULL && root->right != NULL){
            node* temp = root->right;
            free(root);
            return temp;
        }
        //Both children are present
        else{
            node* temp = minValueNode(root->right);
            root->data = temp->data;
            root->right = deleteNode(root->right,temp->data);
        }
    }
    return root;
}
void inorderTraversal(node* root){
    node* temp = root;
    if(temp!= NULL){
        inorderTraversal(root->left);
        printf("%d ",root->data);
        inorderTraversal(root->right);
    }
}
int main(){
    node* root = NULL;
    // int choice = 1,data;
    // while(choice != 0 && choice == 1){
    //     printf("Enter the value : ");
    //     scanf("%d",&data);
    //     root = insertBST(root,data);
    //     printf("Press 1 for entering more values else press 0 ");
    //     scanf("%d",&choice);
    // }
    root = insertBST(root, 50);
    root = insertBST(root, 30);
    root = insertBST(root, 20);
    root = insertBST(root, 40);
    root = insertBST(root, 70);
    root = insertBST(root, 60);
    root = insertBST(root, 80);

    printf("Inorder Traversal is : ");
    inorderTraversal(root);
    deleteNode(root,60);
    printf("\nAfter deleting 60 : ");
    inorderTraversal(root);
}