#include<iostream>
using namespace std;

struct Node {
    int data;
    Node* next;
    Node(int val) {
        data = val;
        next = nullptr;
    }
};
class LinkedList {
public:
    Node* head;
    Node* tail;
    
    LinkedList() {
        head = nullptr;
        tail = nullptr;
    }

    void insert(int val) {
        Node* newNode = new Node(val);
        if (!head) {
            head = tail = newNode;
        } else {
            tail->next = newNode;
            tail = newNode;
        }
    }

    void print() {
        Node* temp = head;
        while (temp) {
            cout << temp->data << " -> ";
            temp = temp->next;
        }
        cout << "NULL\n";
    }

    Node* merge(Node* left, Node* right) {
        if (!left) return right;
        if (!right) return left;
        Node* result = nullptr;
        if (left->data <= right->data) {
            result = left;
            result->next = merge(left->next, right);
        } else {
            result = right;
            result->next = merge(left, right->next);
        }
        return result;
    }

    Node* getMiddle(Node* start) {
        if (!start || !start->next) return start;
        
        Node* slow = start;
        Node* fast = start->next;
        
        while (fast && fast->next) {
            slow = slow->next;
            fast = fast->next->next;
        }
        return slow;
    }

    Node* mergeSort(Node* start) {
        if (!start || !start->next) return start;
        
        Node* middle = getMiddle(start);
        Node* nextToMiddle = middle->next;
        middle->next = nullptr; 
        
        Node* left = mergeSort(start);
        Node* right = mergeSort(nextToMiddle);
        
        return merge(left, right);
    }

    void sort() {
        head = mergeSort(head);

        tail = head;
        while (tail && tail->next) {
            tail = tail->next;
        }
    }
};

int main() {
    LinkedList ll;
    int n, val;

    cout << "Enter the number of elements: ";
    cin >> n;

    cout << "Enter " << n << " elements: ";
    for (int i = 0; i < n; i++) {
        cin >> val;
        ll.insert(val);
    }
    
    cout << "\nOriginal Linked List:\n";
    ll.print();
    ll.sort();
    cout << "\nSorted Linked List:\n";
    ll.print();
}