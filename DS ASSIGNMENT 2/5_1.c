#include<stdio.h>
#include<stdlib.h>
int stack[50],top=-1;
void push(char item);
char pop();

void check(char* expression){
    push('$');    // symbol placed at stack[0]
    int flag=1;
    int i=0;
    while(expression[i]!= '\0'){
        if(expression[i] == '(' ){
            push(expression[i]);
        }
        else if(expression[i] == ')' ){
            if(pop() != '('){
                flag = 0;    // Parenthesis condition failed
                break;
            }
        }
        i++;                // increment of i
    }
    char value = pop();
    if(value != '$'){
        flag = 0;      //if poped value is $ then expression is fully parenthesised
    }

    if(flag == 1){
        printf("Parenthised perfectlly\n");
    }
    else{
        printf("Not parenthised Perfectlly\n");
    }

}
void push(char item)
{
        if(top==(MAX-1))
        {
                printf("Stack Overflow\n");
                return;
        }
        top=top+1;
        stack[top]=item;
}
char pop()
{
        if(top==-1)
        {
                printf("Stack Underflow\n");
                exit(1);
        }
        return(stack[top--]);
}