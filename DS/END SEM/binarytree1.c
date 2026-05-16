#include<stdio.h>
#include<stdlib.h>
typedef struct btree{
    int data;
    struct btree *left,*right;
}btree;
btree* create(int parent_data,int dir){
    btree* root;
    int choiceLeft,choiceRight;
    if(dir == (-1)){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter the root value of binary tree : ");
        scanf("%d",&(root->data));
    }
    else if (dir == 1){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter the left child of %d : ",parent_data);
        scanf("%d",&(root->data));
    }
    else if (dir == 2){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter the right child of %d : ",parent_data);
        scanf("%d",&(root->data));
    }

    printf("Do u want to store left child (0 for no or 1 for yes)");
    scanf("%d",&choiceLeft);
    if(choiceLeft == 0){
        root->left = NULL;
    }
    else{
        root->left = create((root->data),1);
    }

    printf("Do u want to store right child (0 for no or 1 for yes)");
    scanf("%d",&choiceRight);
    if(choiceRight == 0){
        root->right = NULL;
    }
    else{
        root->right = create((root->data),2);
    }


    return root;
}
void inorder(btree* root){
    if(root != NULL){
        inorder(root->left);
        printf("%d ",root->data);
        inorder(root->right);
    }
}
int main(){
    btree* root;
    root = create(-1,-1);
    printf("Binary Tree is : ");
    inorder(root);
    return 0;
}