#include<iostream>
#include<algorithm>

using namespace std;

class LogicalClock{
    private :
        int clock;
        int processId;

    public:
        LogicalClock(int id) : clock(0),processId(id){}


        int internalEvent(){
            clock = clock + 1;
            cout<<"For process"<<processId<<" internal event triggered. Clock = "<<clock<<endl;
            return clock;
        }
        
        int sendEvent(){
            clock = clock + 1;
            cout<<"For process"<<processId<<" send event triggered. Clock = "<<clock<<endl;
            return clock;
        }

        int recieveEvent(int recievedClock){
            clock = max(clock,recievedClock) + 1;
            cout<<"For process"<<processId<<" recieve event triggered. Clock = "<<clock<<endl;
            return clock;
        }

        int getClock(){
            // setter for clock
            return clock;
        }
};

int main(){
    LogicalClock P1(1);
    LogicalClock P2(2);
    LogicalClock P3(3);
    P1.internalEvent();
    P1.internalEvent();
    int internal2 = P2.internalEvent();
    int internal3 = P3.internalEvent();
    int message1 = P2.sendEvent();
    int recieve1 = P3.recieveEvent(message1);
    // internal3 = P3.internalEvent();
    int message2 = P3.sendEvent();
    int recieve2 = P1.recieveEvent(message2);
    // internal1 = P1.internalEvent();
    // cout<<recieve2<<endl;
    int message3 = P1.sendEvent();
    int recieve3 = P2.recieveEvent(message3);
    cout<<recieve3<<endl;
    P1.internalEvent();
    P3.internalEvent();
    P3.internalEvent();
    P3.internalEvent();

    //Final Values
    cout<<"For process 1 final clock value is : "<<P1.getClock()<<endl;
    cout<<"For process 2 final clock value is : "<<P2.getClock()<<endl;
    cout<<"For process 3 final clock value is : "<<P3.getClock()<<endl;

}