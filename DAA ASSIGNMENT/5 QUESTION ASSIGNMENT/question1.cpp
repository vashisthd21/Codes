#include <bits/stdc++.h>
using namespace std;

class PriorityQueue {
   vector<int> heap;

   void heapifyUp(int index) {
       if (index && heap[parent(index)] > heap[index]) {
           swap(heap[index], heap[parent(index)]);
           heapifyUp(parent(index));
       }
   }

   void heapifyDown(int index) {
       int left = leftChild(index);
       int right = rightChild(index);
       int smallest = index;

       if (left < heap.size() && heap[left] < heap[smallest])
           smallest = left;

       if (right < heap.size() && heap[right] < heap[smallest])
           smallest = right;

       if (smallest != index) {
           swap(heap[index], heap[smallest]);
           heapifyDown(smallest);
       }
   }

   int parent(int i) { return (i - 1) / 2; }
   int leftChild(int i) { return (2 * i + 1); }
   int rightChild(int i) { return (2 * i + 2); }

public:
   void push(int element) {
       heap.push_back(element);
       heapifyUp(heap.size() - 1);
   }

   void pop() {
       if (heap.empty()) {
           cout << "Priority queue is empty\n";
           return;
       }
       heap[0] = heap.back();
       heap.pop_back();
       heapifyDown(0);
   }

   int top() {
       if (heap.empty()) {
           cout << "Priority queue is empty\n";
           return -1;
       }
       return heap[0];
   }

   bool isEmpty() {
       return heap.empty();
   }
};

int main() {
   PriorityQueue pq;
   pq.push(1);
   pq.push(5);
   pq.push(51);
   pq.push(20);
   pq.push(10);
   pq.push(25);


   cout << "Top element: " << pq.top() << endl;

   pq.pop();
   cout << "Top element after pop: " << pq.top() << endl;

   return 0;
}
