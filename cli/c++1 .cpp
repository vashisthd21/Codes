#include<iostream>
using namespace std;
int main()
{
    char naam[30] ;
    int no ;
    char interest [40];
    char end[10];
    cout<<"Hey Buddy..\n\nWhat's ur name ?"<<endl;
    cout<<"Note - use underscore instead of space to give space between words... "<<endl;
    cin>>naam;
    cout<<"\n";
    cout<<"Hey "<< naam <<endl;
    cout<<"\n";

    cout<<"What's ur Roll No. "<< naam <<endl;
    cout<<"\n";
    cin>>no;
    cout<<"\n";
    cout<<"So "<< naam << " Ur Roll No. is "<< no << endl;
    cout<<"\n";
    cout<<"Okay "<< naam << " Let's discuss something about ur hobbies.."<<endl;
    cout<<"\n";
    cout<<"What are ur hobbies "<< naam <<endl;
    cout<<"Note - use underscore instead of space to give space between words... "<<endl;

    cout<<"\n";
    cin>>interest;
    cout<<"ohh nice "<< interest << " is very inetresting  "<<endl;
    cout<<"\n";
    cout<<"It's very ineresting to interact with you "<<endl;
    cout<<"Type exit for wrap up "<<endl;
    cin>>end;
    if(end=="exit"){
        cout<<"Good to see u \nBye"<<endl;

    }
    else{
        cout<<"You type the invalid word"<<endl;
        cout<<"\n";
        cout<<"Type exit again"<<endl;
        cin>>end;
        if(end=="exit"){
            cout<<"It's very happy to connect with you \nHave a nice day..."<<endl;
            
        }

    }
    

    


    
}