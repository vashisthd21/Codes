#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int n;
class VectorClock{
    private:
        vector<int> clock;
        int pid;

    public:
        VectorClock(int pid,int n){
            this->pid = pid-1;
            clock.resize(n,0);
        }
        void internalEvent(){
            clock[pid]++;
            cout<<"Process "<<pid+1<<" trigger internal event . Clock : ";
            display();
        }
        vector<int> sendEvent(){
            clock[pid]++;
            cout<<"Process "<<pid+1<<" trigger send event . Clock : ";
            display();
            return clock;
        }
        void receiveEvent(vector<int>& receivedClock) {
            int size = clock.size();
            for (int i = 0;i<size;i++) {
                clock[i] = max(clock[i], receivedClock[i]);
            }
            clock[pid]++;
            cout<<"Process "<<pid+1<<" trigger recieve event . Clock : ";
            display();
        }
        void display(){
            cout<<"[ ";
            for(int c : clock){
                cout<<c<<" ";
            }
            cout<<"]"<<endl;
        }
};
int main(){
    cout<<"Enter the no of processes : ";
    cin>>n;
    VectorClock P1(1,n);
    VectorClock P2(2,n);
    VectorClock P3(3,n);
    P1.internalEvent();
    P2.internalEvent();
    // P3.internalEvent();
    vector<int> message1 = P1.sendEvent();
    P2.receiveEvent(message1);
    vector<int> message2 = P3.sendEvent();
    P2.receiveEvent(message2);
    vector<int> message3 = P2.sendEvent();
    P1.internalEvent();
    P1.receiveEvent(message3);
    P1.internalEvent();
    P2.internalEvent();
    P3.internalEvent();

    cout<<"P1 clock : ";
    P1.display();
    cout<<"P2 clock : ";
    P2.display();
    cout<<"P3 clock : ";
    P3.display();
    return 0;
}