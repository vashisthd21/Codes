// #include <iostream>
// #include <vector>
// #include <cmath>
// using namespace std;

// vector<int> generateBasePrimes(int limit) {
//     vector<bool> isPrime(limit + 1, true);
//     isPrime[0] = isPrime[1] = false;

//     for (int i = 2; i * i <= limit; i++) {
//         if (isPrime[i]) {
//             for (int j = i * i; j <= limit; j += i) {
//                 isPrime[j] = false;
//             }
//         }
//     }

//     vector<int> basePrimes;
//     for (int i = 2; i <= limit; i++) {
//         if (isPrime[i]) {
//             basePrimes.push_back(i);
//         }
//     }
//     return basePrimes;
// }

// vector<int> findPrimesInRange(int m, int n) {
//     int limit = sqrt(n);
//     vector<int> basePrimes = generateBasePrimes(limit);

//     vector<bool> isPrime(n - m + 1, true);

//     for (int p : basePrimes) {
//         int start = max(p * p, (m + p - 1) / p * p); 
//         for (int j = start; j <= n; j += p) {
//             isPrime[j - m] = false;
//         }
//     }

//     vector<int> primes;
//     for (int i = 0; i <= n - m; i++) {
//         if (isPrime[i] && (i + m) > 1) {
//             primes.push_back(i + m);
//         }
//     }
//     return primes;
// }

// int main() {
//     int m, n;
//     cout << "Enter the range [m, n]: ";
//     cin >> m >> n;

//     vector<int> primes = findPrimesInRange(m, n);

//     cout << "Prime numbers between " << m << " and " << n << " are:\n";
//     for (int prime : primes) {
//         cout << prime << " ";
//     }
//     cout << endl;

//     return 0;
// }

// #include <iostream>
// using namespace std;

// double powerFunction(int base, int exponent) {
//     bool isNegative = false;  
//     double result = 1.0;

//     if (exponent < 0) {
//         isNegative = true;
//         exponent = -exponent;  
//     }

//     for (int i = 0; i < exponent; i++) {
//         result = result * base;
//     }

//     if (isNegative) {
//         return 1 / result;
//     }

//     return result;
// }

// int main() {
//     int base, exponent;

//     cout << "Enter a number: ";
//     cin >> base;

//     cout << "Enter exponent: ";
//     cin >> exponent;

//     double res = powerFunction(base, exponent);
//     cout << "Result is: " << res << endl;

//     return 0;
// }



// #include <iostream>
// using namespace std;

// double power(int base, int exponent) {
//     int isNegative=0;
//     double result = 1.0;
//     if(exponent<0) 
//     {   
//         isNegative=1;
//         exponent=-exponent;
//     }
//     while (exponent > 0) {
//         if (exponent % 2 == 1) { 
//             result *= base;
//         }
//         base *= base;           
//         exponent /= 2;          
//     }
    
//     if (isNegative) {
//         return 1 / result;    
//     }
//     return result;
// } 
// int main() {
//     double base;
//     int exponent;

//     cout << "Enter base: ";
//     cin >> base;
//     cout << "Enter exponent: ";
//     cin >> exponent;

//     double res = power(base, exponent);
//     cout << "Result is: " << res << endl;

//     return 0;
// }


#include <iostream>
using namespace std;

double power(double base, int exponent) {
    if (exponent == 0) {
        return 1.0;  
    }

    if (exponent < 0) {
        return 1 / power(base, -exponent);  
    }

    double half = power(base, exponent / 2);  

    if (exponent % 2 == 0) {
        return half * half;  
    } else {
        return half * half * base;  
    }
}

int main() {
    double base;
    int exponent;

    cout << "Enter base: ";
    cin >> base;
    cout << "Enter exponent: ";
    cin >> exponent;

    double res = power(base, exponent);
    cout << "Result is: " << res << endl;

    return 0;
}
