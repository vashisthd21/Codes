#include <iostream>
using namespace std;

int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

int extendedGCD(int a, int b, int &x, int &y) {
    if (b == 0) {
        x = 1;
        y = 0;
        return a; 
    }

    int x1, y1; 
    int gcd = extendedGCD(b, a % b, x1, y1);

    x = y1;
    y = x1 - (a / b) * y1;

    return gcd;
}

int main() {
    int a;
    int b;
    cout<<"Enter a: ";
    cin>>a;
    cout<<"Enter b: "<<" ";
    cin>>b;

    cout << "GCD using Euclidean method: " << gcd(a, b) << endl;

    int x, y;
    int gcdValue = extendedGCD(a, b, x, y);
    cout << "GCD using Extended Euclidean method: " << gcdValue << endl;
    cout << "Coefficients x and y are: " << x << ", " << y << endl;

    return 0;
}