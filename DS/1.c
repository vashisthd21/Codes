// int insertNthPosition(struct Node** head,int data,int position){
//     struct Node* new node = (struct Node*)malloc(sizeof(struct Node));
//     newNode->data = data;
//     newnode->next = Null;
//     if(position ==1){
//         newNode->next = *head;
//         *head = newNode;
//         return 0;
//     }
//     struct Node* temp = *head;
//     fo(int i 1;i<position ;i++){
//         temp = temp->next;
//     }
//     newNode->next = temp->next;
//     temp->next = newNode;
//     return 0;
// }