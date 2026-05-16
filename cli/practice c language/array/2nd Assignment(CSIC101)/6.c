#include <stdio.h>
void check_print(int numbers[]){
    int count =0;
    for (int i = 0; i < 20; i++) {
        int input;
        scanf("%d", &input);

        if (input < 10 || input > 100) {
            printf("Number must be between 10 and 100. Ignoring the input.\n");
            continue;
        }

        int isDuplicate = 0;

        // Check for duplicates in the array
        for (int j = 0; j < count; j++) {
            if (numbers[j] == input) {
                isDuplicate = 1;
                break;
            }
        }

        if (!isDuplicate) {
            numbers[count] = input;
            count++;
            printf("Unique number: %d\n", input);
        } else {
            printf("Duplicate number: %d (ignored)\n", input);
        }
    }

    printf("Unique numbers entered: ");
    for (int i = 0; i < count; i++) {
        printf("%d ", numbers[i]);
    }
}
int main() {
    int numbers[20]; 
    

    printf("Enter 20 numbers between 10 and 100:\n");
    check_print(numbers);
    

    return 0;
}
