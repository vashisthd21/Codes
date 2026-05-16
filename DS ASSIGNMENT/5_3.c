#define MAX_SIZE 100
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