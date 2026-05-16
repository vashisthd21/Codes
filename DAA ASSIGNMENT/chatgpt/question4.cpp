#include<bits/stdc++.h>

using namespace std;

const int TABLE_SIZE = 15;

// Hash Table Class with Different Collision Resolution Methods
class HashTable {
private:
    // Chaining (for collision resolution)
    vector<list<int>> chainTable;

    // Open Addressing (for linear, quadratic probing, and double hashing)
    vector<int> openTable;
    vector<bool> occupied;

public:
    HashTable() {
        chainTable.resize(TABLE_SIZE);
        openTable.resize(TABLE_SIZE, -1);
        occupied.resize(TABLE_SIZE, false);
    }

    // Hash Functions
    int divisionHash(int key) {
        return key % TABLE_SIZE;
    }

    int multiplicationHash(int key) {
        float A = 0.618033; // Example value for multiplication hash
        return int(TABLE_SIZE * fmod(key * A, 1));
    }

    // Chaining Method
    void insertChaining(int key) {
        int index = divisionHash(key);
        chainTable[index].push_back(key);
    }

    bool searchChaining(int key) {
        int index = divisionHash(key);
        for (int element : chainTable[index]) {
            if (element == key)
                return true;
        }
        return false;
    }

    void displayChaining() {
        cout << "Chaining Table:" << endl;
        for (int i = 0; i < TABLE_SIZE; i++) {
            cout << i << " --> ";
            for (int element : chainTable[i]) {
                cout << element << " ";
            }
            cout << endl;
        }
    }

    // Open Addressing - Linear Probing
    void insertLinearProbing(int key) {
        int index = divisionHash(key);
        int probes = 0;

        while (occupied[index]) {
            index = (index + 1) % TABLE_SIZE;
            probes++;
        }

        openTable[index] = key;
        occupied[index] = true;

        cout << "Inserted " << key << " with " << probes + 1 << " probes." << endl;
    }

    bool searchLinearProbing(int key) {
        int index = divisionHash(key);
        int probes = 0;

        while (occupied[index] && probes < TABLE_SIZE) {
            if (openTable[index] == key)
                return true;

            index = (index + 1) % TABLE_SIZE;
            probes++;
        }
        return false;
    }

    // Open Addressing - Quadratic Probing
    void insertQuadraticProbing(int key) {
        int index = divisionHash(key);
        int i = 0;

        while (occupied[(index + i * i) % TABLE_SIZE]) {
            i++;
        }

        index = (index + i * i) % TABLE_SIZE;
        openTable[index] = key;
        occupied[index] = true;

        cout << "Inserted " << key << " at index " << index << " using Quadratic Probing." << endl;
    }

    bool searchQuadraticProbing(int key) {
        int index = divisionHash(key);
        int i = 0;

        while (occupied[(index + i * i) % TABLE_SIZE]) {
            if (openTable[(index + i * i) % TABLE_SIZE] == key)
                return true;
            i++;
        }
        return false;
    }

    // Open Addressing - Double Hashing
    int doubleHash(int key) {
        return 7 - (key % 7); // Secondary hash function to calculate the step size
    }

    void insertDoubleHashing(int key) {
        int index = divisionHash(key);
        int i = 0;

        // Apply double hashing: probe with step size from secondary hash function
        while (occupied[(index + i * doubleHash(key)) % TABLE_SIZE]) {
            i++;
        }

        index = (index + i * doubleHash(key)) % TABLE_SIZE;
        openTable[index] = key;
        occupied[index] = true;

        cout << "Inserted " << key << " at index " << index << " using Double Hashing." << endl;
    }

    bool searchDoubleHashing(int key) {
        int index = divisionHash(key);
        int i = 0;

        // Apply double hashing: probe with step size from secondary hash function
        while (occupied[(index + i * doubleHash(key)) % TABLE_SIZE]) {
            if (openTable[(index + i * doubleHash(key)) % TABLE_SIZE] == key)
                return true;
            i++;
        }
        return false;
    }

    // Display Open Addressing Table
    void displayOpenTable() {
        cout << "Open Addressing Table:" << endl;
        for (int i = 0; i < TABLE_SIZE; i++) {
            if (occupied[i])
                cout << i << " --> " << openTable[i] << endl;
            else
                cout << i << " --> " << "Empty" << endl;
        }
    }
};

int main() {
    HashTable hashTable;

    // test case with different keys: 10, 25, 40
    cout << "Testing Chaining Method called :" << endl;
    hashTable.insertChaining(10);
    hashTable.insertChaining(25);
    hashTable.insertChaining(40);
    hashTable.displayChaining();

    // Test Linear Probing
    cout << "\nTesting Linear Probing Method called :" << endl;
    hashTable.insertLinearProbing(10);
    hashTable.insertLinearProbing(25);
    hashTable.insertLinearProbing(40);
    hashTable.displayOpenTable();

    // Test Quadratic Probing
    cout << "\nTesting Quadratic Probing Method called :" << endl;
    hashTable.insertQuadraticProbing(10);
    hashTable.insertQuadraticProbing(25);
    hashTable.insertQuadraticProbing(40);
    hashTable.displayOpenTable();

    // Test Double Hashing
    cout << "\nTesting Double Hashing Method called :" << endl;
    hashTable.insertDoubleHashing(10);
    hashTable.insertDoubleHashing(25);
    hashTable.insertDoubleHashing(40);
    hashTable.displayOpenTable();

    return 0;
}
