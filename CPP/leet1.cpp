#include<iostream>
using namespace std;
bool rotateString(string s, string goal) {
        int count = 0;
        size_t size = s.length();
        while(s[count] != goal[0]){
                count++;
            }
        for (size_t i = 0; i < size; i++){
            if(s[count] == goal[i]){
                count = (count+1)%size;
                cout << count << endl;
                continue;
            }
            else{
                cout << "break at "<<s[count] << endl;
                return false;
            }
        }
        return true;
    }
int main(){
    cout<< rotateString("defdefdefabcabc","defdefabcabcdef")<<endl;
}
