#include<stdio.h>
#include<stdbool.h>
#define MAX 100
int stack[MAX];
int top = -1;
void push(int val){
    if(top>=(MAX-1)){
        printf("Stack is already full ..\n");
    }
    else{
        top++;
        stack[top] = val;
    }
}
int pop(){
    if(top<0){
        return 0;
    }
    else{
        int value = stack[top];
        top--;
        return value;
    }
}
bool IS_EMPTY(){
    if(top== -1){
        return true;
    }
    else
        return false;
}
void decimalToBinary(int number){
    while(number>0){
        int remainder = number%2;
        push(remainder);
        number /= 2;
    }
}
void displayBinary(){
    while(IS_EMPTY()==false){
        printf("%d",pop());
    }
}
int main(){
    int decimal;
    printf("Enter Decimal Number : ");
    scanf("%d",&decimal);
    if(decimal > 0){
    decimalToBinary(decimal);
    printf("Binary Number of %d is : ",decimal);
    displayBinary();
    }
    else{
        printf("Number is less than or equal to 0 \n");
    }
}