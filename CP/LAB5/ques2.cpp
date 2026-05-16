#include <iostream>
#include <queue>
#include <vector>

using namespace std;

int main() {
    int m, n, val;
    
    cout<<"Enter the number of elements in A: ";
    cin>>m;

    priority_queue<int> A;

    cout<<"Enter "<< m <<" elements for A: ";
    for(int i = 0;i < m;i++){
        cin>>val;
        A.push(val);
    }

    cout<<"Enter the number of elements in B: ";
    cin>>n;

    vector<int> B(n);

    cout<<"Enter "<< n <<" elements for B: ";
    for(int i = 0;i < n;i++){
        cin>>B[i];
    }

    for(int num : B){
        A.push(num);
    }

    cout<<"\nMerged Max Priority Queue: ";
    while(!A.empty()){
        cout<<A.top()<<" ";
        A.pop();
    }

    return 0;
}
