#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// Structure to store information about an item
struct Item {
    int value;
    int weight;
    double ratio;  // value-to-weight ratio
};

// Comparator function to sort items based on the ratio
bool compare(Item a, Item b) {
    return a.ratio > b.ratio;  // Sort in descending order of ratio
}

// Function to solve the Fractional Knapsack problem
double fractionalKnapsack(int W, vector<Item>& items) {
    // Sort items by value-to-weight ratio in decreasing order
    sort(items.begin(), items.end(), compare);

    double totalValue = 0.0;  // Total value in the knapsack

    for (int i = 0; i < items.size(); i++) {
        if (W == 0) break;  // If the knapsack is full, stop.

        // If the item can be fully taken
        if (items[i].weight <= W) {
            W -= items[i].weight;
            totalValue += items[i].value;
        } else {
            // Take the fraction of the remaining item that fits
            totalValue += items[i].value * ((double)W / items[i].weight);
            break;  // Knapsack is now full
        }
    }

    return totalValue;
}

int main() {
    int n, W;
    cout << "Enter the number of items: ";
    cin >> n;
    cout << "Enter the capacity of the knapsack: ";
    cin >> W;

    vector<Item> items(n);

    cout << "Enter the value and weight of each item: \n";
    for (int i = 0; i < n; i++) {
        cin >> items[i].value >> items[i].weight;
        // Calculate value-to-weight ratio for each item
        items[i].ratio = (double)items[i].value / items[i].weight;
    }

    // Calculate the maximum value that can be obtained
    double result = fractionalKnapsack(W, items);

    cout << "Maximum value in the knapsack: " << result << endl;

    return 0;
}

/*
Pseudo Code :
1. Compute the value-to-weight ratio for each item.
2. Sort the items in decreasing order of their value-to-weight ratio.
3. Initialize total value as 0 and remaining capacity as W.
4. For each item:
    a. If the item can be fully added (its weight <= remaining capacity):
        i. Add the whole item to the knapsack.
        ii. Update total value and remaining capacity.
    b. Else, take the fraction of the item that fits in the knapsack.
        i. Add the value of the fraction to the total value.
        ii. The knapsack is now full.
5. Output the total value of the knapsack.
*/