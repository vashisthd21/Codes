#include<iostream>
#include<vector>
#include<map>
using namespace std;

struct Message {
    int sender;
    int seq;      
    string data;
};

class Process {
public:
    int id;
    int Si; 
    map<int, Message> buffer; 

    Process(int id){
        this->id = id;
        Si = 0;
    }

    void tryDeliver() {
        while(buffer.count(Si + 1)){
            Message m = buffer[Si + 1];
            cout<<"P"<<id<<" delivered: "<<m.data<<" (seq="<<m.seq<<", from P"<<m.sender<<")"<<endl;

            buffer.erase(Si + 1);
            Si++;
        }
    }

    void receive(Message msg){
        buffer[msg.seq] = msg;
        tryDeliver();
    }
};

class Sequencer {
public:
    int S; 
    Sequencer(){
        S = 0;
    }

    Message assignSeq(Message msg){
        S++;
        msg.seq = S;
        return msg;
    }
};

int main() {
    Process p1(1), p2(2), p3(3), p4(4);

    Sequencer seq;

    Message m1 = {2, 0, "M1"};
    Message m1_ordered = seq.assignSeq(m1);

    p1.receive(m1_ordered);
    p2.receive(m1_ordered);
    p3.receive(m1_ordered);
    p4.receive(m1_ordered);

    cout << endl;

    Message m2 = {3, 0, "M2"};
    Message m2_ordered = seq.assignSeq(m2);

    p1.receive(m2_ordered);
    p2.receive(m2_ordered);
    p3.receive(m2_ordered);
    p4.receive(m2_ordered);

    cout << endl;

    Message m3 = {4, 0, "M3"};
    Message m3_ordered = seq.assignSeq(m3);

    p3.receive(m3_ordered);
    p1.receive(m3_ordered);

    p2.receive(m3_ordered);
    p4.receive(m3_ordered);

    return 0;
}