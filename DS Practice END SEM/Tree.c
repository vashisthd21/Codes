#include<stdio.h>
#include<stdlib.h>
typedef struct btree
{
    int data;
    struct btree *left,*right;
}btree;

btree* create(int parent_data,int side){
    btree* root;
    int choice;
    if(side == -1){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter root data : ");
        scanf("%d",&(root->data));
    }
    else if(side == 1){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter data of left child of %d : ",parent_data);
        scanf("%d",&(root->data));
    }
    else if(side == 2){
        root = (btree*)malloc(sizeof(btree));
        printf("Enter data of left child of %d : ",parent_data);
        scanf("%d",&(root->data));
    }
    printf("Do U want to store Left child ? ");
    scanf("%d",&choice);
    if(choice == 1){
        root->left = create(root->data,1);
    }
    else{
        root->left = NULL;
    }
    printf("Do U want to store Right child ? ");
    scanf("%d",&choice);
    if(choice == 1){
        root->right = create(root->data,2);
    }
    else{
        root->right = NULL;
    }
    return root;
}
void inorder(btree* root){
    if(root != NULL){
        inorder(root->left);
        printf("%d ",root->data);
        inorder(root->right);
    }

    return ;
}
int main(){
    btree* start;
    start = create(-1,-1);
    printf("Binary tree is : ");
    inorder(start);
    return 0;
}
