#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>

#define MAX_SIZE 100

typedef struct {
    char data[MAX_SIZE];
    int top;
} Stack;

void initialize(Stack *stack) {
    stack->top = -1;
}

void push(Stack *stack, char element) {
    if (stack->top == MAX_SIZE - 1) {
        printf("Stack Overflow\n");
        exit(EXIT_FAILURE);
    }
    stack->data[++stack->top] = element;
}

char pop(Stack *stack) {
    if (stack->top == -1) {
        printf("Stack Underflow\n");
        exit(EXIT_FAILURE);
    }
    return stack->data[stack->top--];
}

int isOperand(char ch) {
    return isalnum(ch);
}

int isOperator(char ch) {
    return (ch == '+' || ch == '-' || ch == '*' || ch == '/');
}

int getPrecedence(char ch) {
    switch (ch) {
        case '+':
        case '-':
            return 1;
        case '*':
        case '/':
            return 2;
        default:
            return 0;
    }
}

void postfixToInfix(char postfix[], char infix[]) {
    Stack stack;
    initialize(&stack);

    int length = strlen(postfix);
    int index = 0;

    for (int i = 0; i < length; i++) {
        char token = postfix[i];

        if (isOperand(token)) {
            infix[index++] = token;
        } else if (isOperator(token)) {
            while (stack.top != -1 && getPrecedence(stack.data[stack.top]) >= getPrecedence(token)) {
                infix[index++] = pop(&stack);
            }
            push(&stack, token);
        }
    }

    while (stack.top != -1) {
        infix[index++] = pop(&stack);
    }

    infix[index] = '\0';
}

void addParentheses(char infix[]) {
    int length = strlen(infix);
    char result[MAX_SIZE * 2];  // Assuming the size required will not exceed twice the input size
    int index = 0;

    for (int i = 0; i < length; i++) {
        if (isOperator(infix[i])) {
            result[index++] = '(';
            result[index++] = infix[i];
            result[index++] = infix[i + 1];
            result[index++] = infix[i];
            result[index++] = ')';
            i++;
        } else {
            result[index++] = infix[i];
        }
    }

    result[index] = '\0';
    strcpy(infix, result);
}

int main() {
    char postfix[MAX_SIZE];
    char infix[MAX_SIZE * 2];  // Assuming the size required will not exceed twice the input size

    printf("Enter a postfix expression: ");
    scanf("%s", postfix);

    postfixToInfix(postfix, infix);
    addParentheses(infix);

    printf("Equivalent fully parenthesized infix expression: %s\n", infix);

    return 0;
}
