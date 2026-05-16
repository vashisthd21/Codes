#include <stdio.h>

void convertToWords(int num) {
    if (num < 1 || num > 9999) {
        printf("Invalid input\n");
        return;
    }

    int thousands = num / 1000;
    int hundreds = (num % 1000) / 100;
    int tens = (num % 100) / 10;
    int units = num % 10;

    if (thousands > 0) {
        switch (thousands) {
            case 1: printf("One Thousand "); break;
            case 2: printf("Two Thousand "); break;
            case 3: printf("Three Thousand "); break;
            // Handle other cases if needed
        }
    }

    if (hundreds > 0) {
        switch (hundreds) {
            case 1: printf("One Hundred "); break;
            case 2: printf("Two Hundred "); break;
            case 3: printf("Three Hundred "); break;
            // Handle other cases if needed
        }
    }

    if (tens > 1) {
        switch (tens) {
            case 2: printf("Twenty "); break;
            case 3: printf("Thirty "); break;
            case 4: printf("Forty "); break;
            case 5: printf("Fifty "); break;
            case 6: printf("Sixty "); break;
            case 7: printf("Seventy "); break;
            case 8: printf("Eighty "); break;
            case 9: printf("Ninety "); break;
        }
    } else if (tens == 1) {
        int teen = num % 100;
        switch (teen) {
            case 11: printf("Eleven "); break;
            case 12: printf("Twelve "); break;
            case 13: printf("Thirteen "); break;
            case 14: printf("Fourteen "); break;
            case 15: printf("Fifteen "); break;
            case 16: printf("Sixteen "); break;
            case 17: printf("Seventeen "); break;
            case 18: printf("Eighteen "); break;
            case 19: printf("Nineteen "); break;
        }
        return;
    }

    if (units > 0) {
        switch (units) {
            case 1: printf("One "); break;
            case 2: printf("Two "); break;
            case 3: printf("Three "); break;
            case 4: printf("Four "); break;
            case 5: printf("Five "); break;
            case 6: printf("Six "); break;
            case 7: printf("Seven "); break;
            case 8: printf("Eight "); break;
            case 9: printf("Nine "); break;
        }
    }
}

int main() {
    int num;

    printf("Enter a number (1 to 9999): ");
    scanf("%d", &num);

    convertToWords(num);

    printf("\n");

    return 0;
}