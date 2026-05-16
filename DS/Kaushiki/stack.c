#include <stdio.h>
#include <string.h>
#include <stdbool.h>

#define MAX_SIZE 100

// Stack data structure
struct Stack {
    int top;
    char items[MAX_SIZE];
};

// Function to initialize the stack
void initialize(struct Stack* stack) {
    stack->top = -1;
}

// Function to push an item onto the stack
void push(struct Stack* stack, char item) {
    if (stack->top == MAX_SIZE - 1) {
        printf("Stack Overflow\n");
        return;
    }
    stack->items[++stack->top] = item;
}

// Function to pop an item from the stack
char pop(struct Stack* stack) {
    if (stack->top == -1) {
        printf("Stack Underflow\n");
        return '\0';
    }
    return stack->items[stack->top--];
}

// Function to check if a given string is a palindrome using a stack
bool isPalindrome(char str[]) {
    struct Stack stack;
    initialize(&stack);
    int length = strlen(str);

    // Push the first half of the string onto the stack
    for (int i = 0; i < length / 2; i++) {
        push(&stack, str[i]);
    }

    // Pop and compare with the second half of the string
    for (int i = (length + 1) / 2; i < length; i++) {
        char current = pop(&stack);

        if (current != str[i]) {
            return false; // Not a palindrome
        }
    }

    return true; // Palindrome
}

int main() {
    char input_string[100];

    printf("Enter a string: ");
    fgets(input_string, sizeof(input_string), stdin);

    // Remove the newline character from input
    input_string[strcspn(input_string, "\n")] = 0;

    if (isPalindrome(input_string))
        printf("The given string is a palindrome.\n");
    else
        printf("The given string is not a palindrome.\n");

    return 0;
}