#include<stdio.h>
#include<stdlib.h>
int main(){
    int j;
    int *ptr = (int *)malloc(5 * sizeof(int));
    for(j=0;j<5;j++){
        *(ptr + j) = j;
    }
    printf("%d \n",*ptr++);
    printf("%d \n",(*ptr)++);
    printf("%d \n",*ptr);
    printf("%d \n",*++ptr);
    printf("%d \n",++*ptr);

}
int calculate_height(node* root){
    if(root == NULL){
        return 0;
    }
    else{
        int leftheight = calculate_height(root->left);
        int rightheight = calculate_height(root->right);
        if(leftheight > rightheight){
            return 1 + leftheight;
        }
        else{
            return 1 + rightheight;
        }
    }
}
int noOfNodes(node* root){
    if(root == NULL){
        return 0;
    }
    else{
        return 1 + noOfNodes(root->left) + noOfNodes(root->right);
    }
}