#include<iostream>
#include<vector>
#include<queue>
using namespace std;

struct Message {
    int sender;
    int timestamp;
    string data;

    bool operator>(const Message &other) const {
        if(timestamp == other.timestamp)
            return sender > other.sender;
        return timestamp > other.timestamp;
    }
};

class Process {
public:
    int id;
    int clock;

    priority_queue<Message, vector<Message>, greater<Message>> pq;

    Process(int id){
        this->id = id;
        clock = 0;
    }

    Message send(string data){
        clock++;
        Message msg;
        msg.sender = id;
        msg.timestamp = clock;
        msg.data = data;

        cout<<"P"<<id<<" sends "<<data<<" with timestamp "<<clock<<endl;
        return msg;
    }

    void receive(Message msg){
        clock = max(clock, msg.timestamp) + 1;

        cout<<"P"<<id<<" received "<<msg.data<<" from P"<<msg.sender<<" timestamp "<<msg.timestamp<<endl;

        pq.push(msg);
        deliver();
    }

    void deliver(){
        while(!pq.empty()){
            Message msg = pq.top();
            pq.pop();

            cout<<"Delivered at P"<<id<<": "<<msg.data<<" (ts="<<msg.timestamp<<", sender="<<msg.sender<<")"<<endl;
        }
    }

    void printFinalClock(){
        cout<<"Final clock of P"<<id<<" : "<<clock<<endl;
    }
};

int main(){
    int n = 4;

    Process P0(0);
    Process P1(1);
    Process P2(2);
    Process P3(3);

    Message m1 = P0.send("M1");
    Message m2 = P0.send("M2");
    Message m3 = P2.send("M3");

    cout<<endl;

    P1.receive(m1);
    P1.receive(m3);
    P1.receive(m2);

    cout<<endl;

    P3.receive(m1);
    P3.receive(m2);
    P3.receive(m3);

    cout<<endl;

    P2.receive(m3);
    P2.receive(m2);
    P2.receive(m1);

    cout<<endl;

    P0.printFinalClock();
    P1.printFinalClock();
    P2.printFinalClock();
    P3.printFinalClock();
}