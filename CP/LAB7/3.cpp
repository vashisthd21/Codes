#include <iostream>
#include <unordered_set>
using namespace std;
struct Node {
    int data;
    Node* next;
    
    Node(int val) {
        data = val;
        next = nullptr;
    }
};

bool hasCycle(Node* head) {
    unordered_set<Node*> visitedNodes;
    
    while (head) {
        if (visitedNodes.find(head) != visitedNodes.end()) {
            return true; 
        }
        visitedNodes.insert(head);
        head = head->next;
    }
    return false;
}

Node* createLinkedList(int n) {
    if (n <= 0) return nullptr;

    int value;
    cout << "Enter " << n << " node values: ";
    cin >> value;
    Node* head = new Node(value);
    Node* tail = head;

    for (int i = 1; i < n; i++) {
        cin >> value;
        tail->next = new Node(value);
        tail = tail->next;
    }
    return head;
}

void createCycle(Node* head, int pos) {
    if (!head || pos == -1) return;
    Node* temp = head;
    Node* cycleStart = nullptr;
    int index = 0;
    while (temp->next) {
        if (index == pos) cycleStart = temp;
        temp = temp->next;
        index++;
    }
    if (cycleStart) {
        temp->next = cycleStart;
    }
}

int main() {
    int n, cyclePosition;
    
    cout << "Enter the number of nodes in the linked list: ";
    cin >> n;
    
    Node* head = createLinkedList(n);
    if(!head) {
        cout << "Empty linked list\n";
        return 0;
    }
    cout << "Enter cycle position (-1 for no cycle): ";
    cin >> cyclePosition;
    createCycle(head, cyclePosition);

    if (hasCycle(head)) {
        cout << "Cycle detected\n";
    } else {
        cout<< "No Cycle detected\n";
    }
}