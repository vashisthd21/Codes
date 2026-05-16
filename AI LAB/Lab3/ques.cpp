#include <bits/stdc++.h>
using namespace std;

int evaluateGameTree(vector<int> gameTree, int depth, bool isMaxLevel) {
    vector<int> upperLevel;
    
    while (depth--) {
        for (size_t i = 0; i < gameTree.size(); i += 2) {
            if (isMaxLevel)
                upperLevel.push_back(max(gameTree[i], gameTree[i + 1]));
            else
                upperLevel.push_back(min(gameTree[i], gameTree[i + 1]));
        }
        isMaxLevel = !isMaxLevel;
        gameTree = move(upperLevel);
        upperLevel.clear();
    }
    
    return gameTree[0];
}

int main() {
    vector<int> gameTree;
    int leafCount, value;

    cout<<"Enter the number of leaf nodes (must be power of 2): ";
    cin>>leafCount;

    if (leafCount <= 0 || (leafCount & (leafCount - 1)) != 0) {
        cout<<"Invalid number of leaf nodes. Must be a power of 2.\n";
        return 1;
    }

    cout<<"Enter the leaf node values:\n";
    for (int i = 0; i < leafCount; ++i) {
        cin>>value;
        gameTree.push_back(value);
    }

    int depth = log2(gameTree.size());
    int result = evaluateGameTree(gameTree, depth, true);

    cout<<"Final result after Minimax evaluation: " << result << endl;

    return 0;
}
