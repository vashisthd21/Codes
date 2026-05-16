#include <bits/stdc++.h>
using namespace std;

class Process {
public:
    int id;
    set<int> values; 
    set<int> delta;  

    Process(int i, int val) {
        id = i;
        values.insert(val);
        delta.insert(val);
    }
};

vector<set<int>> send_delta(vector<Process> &p) {
    int n = p.size();
    vector<set<int>> temp(n);

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            temp[j].insert(p[i].delta.begin(), p[i].delta.end());
        }
    }
    return temp;
}

void update_all(vector<Process> &p, vector<set<int>> &temp) {
    int n = p.size();

    for (int i = 0; i < n; i++) {
        set<int> new_delta;

        for (auto v : temp[i]) {
            if (p[i].values.count(v) == 0) {
                p[i].values.insert(v);
                new_delta.insert(v);
            }
        }

        p[i].delta = new_delta; 
    }
}

void print_state(vector<Process> &p) {
    for (auto &proc : p) {
        cout << "P" << proc.id << ": { ";
        for (auto v : proc.values) {
            cout << v << " ";
        }
        cout<<"}"<<endl;
    }
    cout<<endl;
}

int main() {
    int n = 4;
    int rounds = 3;

    vector<Process> p;
    p.push_back(Process(0, 5));
    p.push_back(Process(1, 10));
    p.push_back(Process(2, 15));
    p.push_back(Process(3, 20));

    for(int r= 0;r< rounds; r++){
        cout<<"Round "<<r + 1<<":"<<endl;
        vector<set<int>> temp = send_delta(p);
        update_all(p, temp);
        print_state(p);
    }

    cout<<"Final Decision: "<<endl;
    for(auto &proc : p){
        cout<<"P"<<proc.id<<" -> "<<*proc.values.begin()<<endl;
    }

    return 0;
}