#include <stdio.h>
#include <stdlib.h>
#define SIZE 10
#define c1 2 
#define c2 3

void init(int arr[]) {
    for (int i = 0; i < SIZE; i++) {
        arr[i] = -1;
    }
}

int hashFunc(int key) {
    return key % SIZE;
}

int probe(int arr[], int hash) {
    int i = 0;
    int val;
    do {
        val = (hash + i * c1 + i * i * c2) % SIZE;
        if (arr[val] == -1) {
            return val;
        }
        i++;
    } while (i < SIZE);
    return -1; // Table is full
}

void insertVal(int arr[], int key) {
    int hash = hashFunc(key);
    if (arr[hash] == -1) {
        arr[hash] = key;
    } else {
        printf("Collision occurs for value %d\n", key);
        int val = probe(arr, hash);
        if (val != -1) {
            arr[val] = key;
        } else {
            printf("Hash table is full, cannot insert %d\n", key);
        }
    }
}

void print(int arr[]) {
    for (int i = 0; i < SIZE; i++) {
        if (arr[i] == -1) {
            printf("[-1] ");
        } else {
            printf("[%d] ", arr[i]);
        }
    }
    printf("\n");
}

int main() {
    int arr[SIZE];
    init(arr);
    insertVal(arr, 10);
    insertVal(arr, 20);
    insertVal(arr, 11);
    insertVal(arr, 36);
    insertVal(arr, 24);
    insertVal(arr, 77);
    insertVal(arr, 29);
    insertVal(arr, 98);
    insertVal(arr, 22);
    insertVal(arr, 13);
    insertVal(arr, 12); // Attempt to insert into a full table
    printf("Stored values are: ");
    print(arr);
    return 0;
}
