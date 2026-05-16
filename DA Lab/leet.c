#include<stdio.h>
#include<string.h>
int sumOfDigits(int num) {
    int sum = 0;
    while (num > 0) {
        sum += num % 10;
        num /= 10;
    }
    return sum;
}

int digitalRoot(int num) {
    if (num == 0) return 0;
    return 1 + (num - 1) % 9;
}

int getLucky(char* s, int k) {
    int count = 0;
    int length = strlen(s);  
    for (int i = 0; i < length; i++) {
        int num = s[i] - 'a' + 1;  
        count += sumOfDigits(num);
    }
    printf("%d ", count);
    if(k==1){
        return count;
    }
    while (k > 1) {
        count = sumOfDigits(count);
        k--;
    }

    return count;
}
int main(){
    int result = getLucky("vbyytoijnbgtyrjlsc",2);
    printf("%d",result);
}