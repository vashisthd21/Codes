#include<iostream>
#include<queue>
#include<vector>
#include<string>
#include<unordered_map>
using namespace std;

struct Movie {
    string name;   
    int views;      
    string code;    
};

struct HuffmanNode {
    int freq;
    union {
        string* movieName;  
        struct {
            HuffmanNode* left;
            HuffmanNode* right;
        } children;
    };
    bool isLeaf;

    HuffmanNode(string* name, int f) {
        freq = f;
        isLeaf = true;
        movieName = name;
    }

    HuffmanNode(HuffmanNode* l, HuffmanNode* r) {
        freq = l->freq + r->freq;
        isLeaf = false;
        children.left = l;
        children.right = r;
    }
};

struct Compare {
    bool operator()(HuffmanNode* a, HuffmanNode* b) {
        return a->freq > b->freq;
    }
};

void assignCodes(HuffmanNode* root, string code, unordered_map<string, string>& codeMap) {
    if (!root) return;
    if (root->isLeaf) {
        codeMap[*root->movieName] = code;  
        return;
    }
    assignCodes(root->children.left, code + "0", codeMap);
    assignCodes(root->children.right, code + "1", codeMap);
}

void freeTree(HuffmanNode* root) {
    if (!root) return;
    if (!root->isLeaf) {
        freeTree(root->children.left);
        freeTree(root->children.right);
    }
    delete root;
}

int main() {
    int n;
    cout<<"Enter number of movies: ";
    cin>>n;
    cin.ignore();

    vector<Movie> movies(n);

    for (int i = 0; i < n; ++i) {
        cout << "Enter movie name: ";
        getline(cin, movies[i].name);
        cout << "Enter view count: ";
        cin >> movies[i].views;
        cin.ignore();
    }

    priority_queue<HuffmanNode*, vector<HuffmanNode*>, Compare> pq;
    for (int i = 0; i < n; ++i) {
        string* namePtr = &movies[i].name;  // Using string pointer instead of new char[]
        pq.push(new HuffmanNode(namePtr, movies[i].views));
    }

    while (pq.size() > 1) {
        HuffmanNode* left = pq.top(); pq.pop();
        HuffmanNode* right = pq.top(); pq.pop();
        pq.push(new HuffmanNode(left, right));
    }

    HuffmanNode* root = pq.top();

    unordered_map<string, string> codeMap;
    assignCodes(root, "", codeMap);

    for (int i = 0; i < n; ++i) {
        movies[i].code = codeMap[movies[i].name];
    }

    cout << "\nHuffman Codes:\n";
    for (const auto& movie : movies) {
        cout<<"Movie: "<<movie.name<<", Views: "<< movie.views<<", Code: " <<movie.code<<endl;
    }

    freeTree(root);

    return 0;
}
