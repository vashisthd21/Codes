#include <iostream>
using namespace std;

int gcd(int a, int b) { // using loop
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}
int gcdRecursive(int a,int b){
    if(a<b){
        return gcdRecursive(b,a);
    }
    if(b == 0){
        return a;
    }
    return gcdRecursive(b,a%b);
}
int main() {
    int a;
    int b;
    cout<<"Enter a: ";
    cin>>a;
    cout<<"Enter b: ";
    cin>>b;

    cout << "GCD using Euclidean method(using loop) : " << gcd(a, b) << endl;
    cout << "GCD using Euclidean method(using recursion) : " << gcdRecursive(a, b) << endl;


    return 0;
}