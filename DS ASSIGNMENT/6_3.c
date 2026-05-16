#include<stdio.h>
#include<stdbool.h>
#include<stdlib.h>
#define size 60
int n = size / 3;
int stack[size],top[3];
void push(int value,int i){
    if(i==0){
        if(top[i] == 0){
            printf("Stack Overflow \n");
        }
        else{
            top[i]--;
            stack[top[i]] = value;
        }
    }
    else{
        if(top[i] == (i+1)*(n-1)){
            printf("Stack Overflow\n");
        }
        else{
            top[i]++;
            stack[top[i]] = value;
        }
    }
}
int pop(int i){
    if(i == 0){
        if(top[i] > (n-1)){
            printf("Stack Empty \n");
            exit(1);
        }
        else{
            top[i]++;
            return stack[top[i]];
        }
    }
    else{
        if(top[i] < i*n){
            printf("Stack Empty \n");
            exit(1);
        }
        else{
            top[i]--;
            return stack[top[i]];
        }
    }
}
bool is_Empty(int i){
    if(i == 0){
        if(top[i] == n){
            return true;
        }
        else{
            return false;
        }
    }
    else{
        if(top[i] < (i*n)){
            return true;
        }
        else{
            return false;
        }
    }
}
bool is_Full(int i){
    if(i == 0){
        if(top[i] == 0){
            return true;
        }
        else{
            return false;
        }
    }
    else{
        if(top[i] == (i+1)*(n-1)){
            return true;
        }
        else{
            return false;
        }
    }
}
int main(){
    top[0] = n;
    top[1] = (1*n)-1;
    top[2] = (2*n)-1;
    int choice,value,i,deleted;
    do{
        printf("Enter your choice : \n1. Push\n2. Pop\n3. IsFull\n4. IsEmpty\n5. Exit\n");
        scanf("%d",&choice);
        switch (choice)
        {
        case 1:printf("Enter value to be inserted : ");
            scanf("%d",&value);
            printf("Enter stack index : ");
            scanf("%d",&i);
            push(value,i);
            break;
        case 2:printf("Enter stack index for deleting : ");
            scanf("%d",&i);
            deleted = pop(i);
            printf("Deleted vlue is %d \n",deleted);
            break;
        case 3:printf("Enter stack index : ");
            scanf("%d",&i);
            if(is_Full(i) == true){
                printf("Stack is Full\n");
            }
            else{
                printf("Stack is not Full\n");
            }
            break;
        case 4:printf("Enter stack index : ");
            scanf("%d",&i);
            if(is_Empty(i) == true){
                printf("Stack is Empty\n");
            }
            else{
                printf("Stack is not Empty\n");
            }
            break;
        case 5:
            break;
        default:
            printf("Invalid Input !!\n");
            break;
        }
    }while(choice!=5);

    return 0;
}