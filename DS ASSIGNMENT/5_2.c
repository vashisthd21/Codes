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
int power(int x,int i){
    if(i==0)
        return 1;
    else
        return x*power(x,i-1);
}
bool IS_EMPTY(){
    if(top== -1){
        return true;
    }
    else
        return false;
}
int decimalToBinary(int number){
    while(number>0){
        int remainder = number%2;
        push(remainder);
        number /= 2;
    }
    int sum =0;
    for(int i=top;i>-1;i--){
        sum = sum + (pop()*power(10,i));
    }
    return sum;
}
int main(){
    int decimal;
    printf("Enter Decimal Number : ");
    scanf("%d",&decimal);
    if(decimal > 0){
    
    int binary = decimalToBinary(decimal);
    printf("Binary Number of %d is : %d ",decimal,binary);
    
    }
    else{
        printf("Number is less than or equal to 0 \n");
    }
}