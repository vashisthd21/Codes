#include<stdio.h>
#include<stdlib.h>

typedef struct DLLnode{
    int data;
    struct DLLnode *prev, *next;
} node;

node* reverse(node* start){
    node *temp, *curr;
    temp = NULL;
    curr = start;
    while (curr != NULL) {
        temp = curr->prev;
        curr->prev = curr->next;
        curr->next = temp;
        curr = curr->prev;
    }
    // Check if temp is not NULL
    if(temp != NULL){
        // Update start pointer
        start = temp->prev;
    }
    return start;
}

node* create(){
    int val;
    node *start, *temp, *curr;
    printf("Enter data : ");
    scanf("%d", &val);
    if(val == -1){
        start = NULL;
        return start;
    }
    start = (node*)malloc(sizeof(node));
    start -> prev = NULL;
    start -> data = val;
    curr = start;
    printf("Data Stored Successfully .....\n");
    while(val != -1){
        printf("Enter data : ");
        scanf("%d",&val);
        if(val == -1){
            break;
        }
        else{
            temp = (node*)malloc(sizeof(node));
            temp -> data = val;
            curr -> next = temp;
            temp -> prev = curr;
            curr = temp;
            printf("Data Stored Successfully .....\n");
        }
    }
    curr -> next = NULL;
    return start;
}

void traverse(node* head){
    node* temp = head;
    while(temp != NULL){
        printf("%d ",temp->data);
        temp = temp->next;
    }
    printf("\n");
}

int main(){
    node* start;
    start = create();
    printf("Linked list is : ");
    traverse(start);
    // Assign the new start pointer after reversing
    start = reverse(start);
    printf("Reversed linked list is : ");
    traverse(start);
    return 0;
}
