#include<iostream>
#include"class.cpp"      // Used to link class or object defined in other file 
using namespace std;
class Hero {
    int health;
    char name[100];
    char level;
};
int main(){
    // static allocation
    Hero Sharma;
    
    // dynamically allocation
    Hero *h = new Hero;
    return 0;
}