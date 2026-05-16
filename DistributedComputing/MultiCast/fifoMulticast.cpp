#include<iostream>
#include<vector>
#include<map>

using namespace std;
struct Message{
    int sender;
    int seq;
    string data;
};
class Process{
    public:
        int id;
        int n;
        int send_seq;
        vector<int> expected;
        map<int,vector<Message>> buffer;
        
        Process(int id,int n){
            this->id = id;
            this->n = n;
            send_seq = 0;
            expected.resize(n,1);
        }
        
        Message send(string data){
            send_seq++;
            Message msg = {id,send_seq,data}; //here id is the sender id
            cout<<"Process "<<id<<" sends: "<<data<< " (seq=" << send_seq << ")"<<endl;
            return msg;
        }

        void receive(Message msg){
            cout << "Process "<<id<<" received message from P"<< msg.sender <<" (seq="<<msg.seq <<")"<<endl;

            int sender = msg.sender;

            if (msg.seq == expected[sender]) {
                deliver(msg);
                expected[sender]++;
                checkBuffer(sender);
            } else {
                cout << "Buffered message from P"<< sender <<" (seq="<<msg.seq <<")"<<endl;
                buffer[sender].push_back(msg);
            }
        }
        void deliver(Message msg) {
            cout<<"Delivered at P" << id << ": "<< msg.data <<endl;
        }

        void checkBuffer(int sender) {
            bool delivered;
            do {
                delivered = false;
                for (auto p = buffer[sender].begin(); p != buffer[sender].end(); ++p) {
                    if (p->seq == expected[sender]) {
                        deliver(*p);
                        expected[sender]++;
                        buffer[sender].erase(p);
                        delivered = true;
                        break;
                    }
                }
            } while (delivered);
        }
};
int main() {

    int n = 4;
    Process P0(0, n);
    Process P1(1, n);
    Process P2(2, n);
    Process P3(3, n);

    Message m1_1 = P0.send("M1:1");
    Message m1_2 = P0.send("M1:2");

    Message m3_1 = P2.send("M3:1");

    P1.receive(m1_1);
    P1.receive(m3_1);
    P1.receive(m1_2);

    P3.receive(m1_1);
    P3.receive(m1_2);
    P3.receive(m3_1);

    P2.receive(m3_1);
    P2.receive(m1_2);
    P2.receive(m1_1);

    return 0;
}