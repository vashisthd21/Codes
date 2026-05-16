#include <stdio.h>
#include <stdlib.h>

typedef struct node{
    int data;
    struct node* next;
}node;

void insert (int val,node** rear,node** front)
{
    node* temp = (node*)malloc(sizeof(node));
    temp -> data = val;
    if (*rear != NULL)
    {
        (*rear) -> next = temp; 
        *rear = temp;
    }
    else
    {
        *rear = temp;
        *front = *rear;
    }
}
int delete(node *front,node rear)
{
    if (*front == rear)
    {
        printf("Empty");
        return -101;
    }
    
    node *temp = *front;
    *front = temp -> next;
    int val = (*front) -> data;
    free(temp);
    return val;
}
void display(node* front,node* rear)
{
    if (front == rear)
    {
        printf("Empty");
        return;
    }
    node *temp = front;
    while (temp != rear)
    {
        printf("%d ",temp -> data);
        temp = temp -> next;
    }
}
int main()
{
    node *front = NULL,*rear = NULL;
    insert(4,&rear,&front);
    insert(5,&rear,&front);
    insert(6,&rear,&front);
    insert(8,&rear,&front);
    insert(9,&rear,&front);
    delete(&front,rear);
    display(front,rear);
}