#include<iostream>
#include<vector>
#include<set>
using namespace std;

class Process{
    public:
    int id;
    set<pair<vector<int>,int>> st;
    vector<int> clock;

    Process(int n,int id){
        this->id=id;
        clock.resize(n);
    }

    void internalEvent(){
        clock[id]++;
    }

    vector<int> sendEvent(){
        clock[id]++;
        return clock;
    }

    void solveBuffer(){
        set<pair<vector<int>,int>> cpy=st;
        for(auto i=cpy.begin();i!=cpy.end();i++){
            pair<vector<int>,int> it=*(i);
            vector<int> msg=it.first;
            int idx=it.second;
            bool second=true;
            for(int i=0;i<int(msg.size());i++){
                if(i!=idx){
                    if(msg[i]>clock[i]){
                        second=false;
                        break;
                    }
                }
            }
            if(clock[idx]+1==msg[idx] && second){
                clock[idx]+=1;
                st.erase(it);
            }
        }
    }

    void receiveEvent(vector<int> msg,int idx){
        bool second=true;
        for(int i=0;i<int(msg.size());i++){
            if(i!=idx){
                if(msg[i]>clock[i]){
                    second=false;
                    break;
                }
            }
        }
        if(msg[idx]==clock[idx]+1 && second){
            clock[idx]=msg[idx];
            if(!st.empty()){
                solveBuffer();
            }
        }else{
            st.insert({msg,idx});
        }
        // for(int i=0;i<3;i++){
        //     cout<<clock[i];
        // }
    }

};

int main(){
    Process *p1=new Process(4,0);
    Process *p2=new Process(4,1);
    Process *p3=new Process(4,2);
    Process *p4=new Process(4,3);
    // cout<<"strart";

    vector<int> m1=p1->sendEvent();
    p2->receiveEvent(m1,0);
    p4->receiveEvent(m1,0);
    vector<int> m2=p2->sendEvent();
    p1->receiveEvent(m2,1);
    p3->receiveEvent(m2,1);
    vector<int> m3=p4->sendEvent();
    p1->receiveEvent(m3,3);
    p2->receiveEvent(m3,3);
    p3->receiveEvent(m3,3);
    p4->receiveEvent(m2,1);
    p3->receiveEvent(m1,0);
    


    // vector<int> m2=p1->sendEvent();

    
    // vector<int> m3=p1->sendEvent();
    // cout<<"End";
    // cout<<m1<<m2<<m3<<endl;
    

    // for(int i=0;i<3;i++){
    //     cout<<p2->clock[i];
    // }
    // p2->receiveEvent(m1,0);
    // for(int i=0;i<3;i++){
    //     cout<<p2->clock[i];
    // }
    // p2->receiveEvent(m3,0);
    // cout<<"EndFinal";

    cout<<"P1: ";
    for(int i=0;i<4;i++){
        cout<<p1->clock[i];
    }
    cout<<endl;
    cout<<"P2: ";
    for(int i=0;i<4;i++){
        cout<<p2->clock[i];
    }
    cout<<endl;
    cout<<"P3: ";
    for(int i=0;i<4;i++){
        cout<<p3->clock[i];
    }
    cout<<endl;
    cout<<"P4: ";
    for(int i=0;i<4;i++){
        cout<<p4->clock[i];
    }
}