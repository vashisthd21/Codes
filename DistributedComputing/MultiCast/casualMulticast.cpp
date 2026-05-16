#include<iostream>
#include<vector>
#include<map>
using namespace std;

struct Message {
    int sender;
    vector<int> timestamp;
    string data;
};

class Process {
public:
    int id;
    int n;
    vector<int> vectorClock;
    vector<Message> buffer;
    Process(int id,int n) {
        this->id = id;
        this->n = n;
        vectorClock.resize(n, 0);
    }

    Message send(string data) {
        vectorClock[id]++;
        Message msg;
        msg.sender = id;
        msg.timestamp = vectorClock;
        msg.data = data;
        cout<<"Process "<<id<<" sends: "<<data<<" vectorClock: ";
        printVector(msg.timestamp);
        return msg;
    }

    void receive(Message msg){
        cout<<"Process "<<id<<" received from P"<<msg.sender<<" vectorClock: ";
        printVector(msg.timestamp);
        if(canDeliver(msg)){
            deliver(msg);
            checkBuffer();
        } 
        else{
            cout<<"Buffered message: "<<msg.data<<endl;
            buffer.push_back(msg);
        }
    }

    bool canDeliver(Message msg){
        int s = msg.sender;
        if(msg.timestamp[s] != vectorClock[s] + 1)
            return false;
        for(int i = 0; i < n; i++){
            if(i != s && msg.timestamp[i] > vectorClock[i])
                return false;
        }
        return true;
    }

    void deliver(Message msg){
        cout<<"Delivered at P"<<id<<": "<<msg.data<<endl;
        for(int i = 0; i < n; i++)
            vectorClock[i] = max(vectorClock[i], msg.timestamp[i]);
    }

    void checkBuffer(){
        bool delivered;
        do{
            delivered = false;
            for(auto it = buffer.begin(); it != buffer.end(); it++){
                if(canDeliver(*it)){
                    deliver(*it);
                    buffer.erase(it);
                    delivered = true;
                    break;
                }
            }
        } while(delivered);
    }

    void printVector(vector<int> v) {
        cout<<"[ ";
        for (int x : v)cout<<x<<" ";
        cout<<"]"<<endl;
    }
    
    void printFinalClock() {
        cout << "Final clock of P" << id << " : ";
        printVector(vectorClock);
    }
};
int main() {
    int n = 4;

    Process P0(0, n);
    Process P1(1, n);
    Process P2(2, n);
    Process P3(3, n);
    Message m1 = P0.send("M1");
    Message m2 = P0.send("M2");
    Message m3 = P2.send("M3");
    cout << endl;
    P1.receive(m1);
    P1.receive(m3);
    P1.receive(m2);
    cout << endl;
    P3.receive(m1);
    P3.receive(m2);
    P3.receive(m3);
    cout << endl;
    P2.receive(m3);
    P2.receive(m2);
    P2.receive(m1);
    cout<<endl;
    P0.printFinalClock();
    P1.printFinalClock();
    P2.printFinalClock();
    P3.printFinalClock();
}