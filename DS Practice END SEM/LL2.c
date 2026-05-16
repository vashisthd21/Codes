#include<stdio.h>
#include<stdlib.h>
typedef struct node{
    int data;
    struct node* link;
}node;
node* create(){
    node* start;
    start = (node*)malloc(sizeof(node));
    int data;
    printf("Enter the data to 1st Node : ");
    scanf("%d",&data);
    if(data != -1){
        start->data = data; 
    }
        node* temp;
        node* curr = start;
    while(data != -1){
        printf("Enter data : ");
        scanf("%d",&data);
        if(data != -1){
            temp = (node*)malloc(sizeof(node));
            temp->data = data;
            curr->link = temp;
            curr = temp;
        }
        curr->link = NULL;
    }
    return start;
}
void display(node* head){
    node* temp = head;
    while(temp!=NULL){
        printf("%d ",temp->data);
        temp = temp->link;
    }
    printf("\n");
}
node* reverse(node* start){
    if(start == NULL){
        return start;
    }
    node *prev,*curr,*next;
    prev = start;
    curr = start->link;
    prev->link = NULL;
    while(curr != NULL){
        next = curr->link;
        curr-> link = prev;
        prev = curr;
        curr = next;
    }
    start = prev;   
    return start;
}
int main(){
    node* start;
    start = create();
    printf("Linked list is : ");
    display(start);
    start = reverse(start);
    printf("Reverse Linked list is : ");
    display(start);
    return 0;
}