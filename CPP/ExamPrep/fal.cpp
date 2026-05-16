#include<iostream>
#include<vector>
using namespace std;
unsigned int swapEndian(unsigned int a) {
        return ((a >> 24) & 0xFF)       | // Byte 3 (78) to position 0
               ((a >> 8)  & 0xFF00)     | // Byte 2 (56) to position 1
               ((a << 8)  & 0xFF0000)   | // Byte 1 (34) to position 2
               ((a << 24) & 0xFF000000);  // Byte 0 (12) to position 3
    }
    
    int main() {
        unsigned int a = 0x78563412;
        unsigned int result = swapEndian(a);
        printf("%08x\n", result); // Outputs: 78563412
        return 0;
    }