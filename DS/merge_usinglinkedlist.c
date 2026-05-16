#include <stdio.h>
#include <stdlib.h>

// Define the ListNode structure
struct ListNode {
    int val;
    struct ListNode *next;
};

// Function to merge two sorted linked lists
struct ListNode* merge(struct ListNode* left, struct ListNode* right) {
    struct ListNode* dummy = (struct ListNode*)malloc(sizeof(struct ListNode));
    struct ListNode* current = dummy;

    // Merge two sorted linked lists
    while (left && right) {
        if (left->val < right->val) {
            current->next = left;
            left = left->next;
        } else {
            current->next = right;
            right = right->next;
        }
        current = current->next;
    }

    // Append remaining nodes if any
    if (left)
        current->next = left;
    if (right)
        current->next = right;

    return dummy->next;
}

// Function to get the middle of the linked list
struct ListNode* get_middle(struct ListNode* head) {
    struct ListNode* slow = head;
    struct ListNode* fast = head;

    while (fast->next != NULL && fast->next->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;
    }
    return slow;
}

// Merge Sort function
struct ListNode* merge_sort(struct ListNode* head) {
    if (!head || !head->next)
        return head;

    // Split the linked list into two halves
    struct ListNode* mid = get_middle(head);
    struct ListNode* left_half = head;
    struct ListNode* right_half = mid->next;
    mid->next = NULL;

    // Recursively sort both halves
    struct ListNode* left_sorted = merge_sort(left_half);
    struct ListNode* right_sorted = merge_sort(right_half);

    // Merge the sorted halves
    return merge(left_sorted, right_sorted);
}

// Function to create a new node
struct ListNode* createNode(int value) {
    struct ListNode* newNode = (struct ListNode*)malloc(sizeof(struct ListNode));
    newNode->val = value;
    newNode->next = NULL;
    return newNode;
}

// Function to print the linked list
void printList(struct ListNode* head) {
    struct ListNode* temp = head;
    while (temp != NULL) {
        printf("%d ", temp->val);
        temp = temp->next;
    }
    printf("\n");
}

int main() {
    // Example usage
    // Create a linked list
    struct ListNode* head = createNode(3);
    head->next = createNode(2);
    head->next->next = createNode(4);
    head->next->next->next = createNode(1);

    // Sort the linked list using merge sort
    struct ListNode* sorted_head = merge_sort(head);

    // Print the sorted linked list
    printList(sorted_head);

    // Free allocated memory
    while (sorted_head != NULL) {
        struct ListNode* temp = sorted_head;
        sorted_head = sorted_head->next;
        free(temp);
    }

    return 0;
}
