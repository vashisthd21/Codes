#include<stdio.h>              //header file for input nd output 
#include<stdbool.h>            //header file used for bool type 
#include<math.h>               //header file used for mathematical operations 
#include<string.h>             //header file used for string type data type
/* Ternary operator:- We use the ternary operator to run one code when the condition is true and another code when 
the condition is false ... for example 
format specifier for bool data type is %b */
/* int main(){
    int a;
    printf("Enter the number a\n");
    scanf("%d",&a);
    (a%2==0? printf("Even"):printf("Odd"));
    return 1;
}   */
/*int main(){
    int n ;
    int i=1;
    printf("Enter the value of n \n");
    scanf("%d",&n);
    do{
        printf("%d*%d=%d\n",n,i,n*i);
        i++;
    }
    while(i<=10);
    return 1;
} */
/* int main(){
    int a;
    bool flag = true ;
    printf("Enter the value of a \n");
    scanf("%d",&a);
    if(a%2==0){
        flag = true ;
    }
    else if(a%2!=0){
        flag = false ;
    }
    else 
    printf("Wrong input \n");

    printf("%d is even . this is %bl",a,flag);
    return 1;
} */
/*int main(){
    char ch;
    int score =0;
    printf("What is the value of x for  which x^2 -5x +6 =0?\n a:(3,4)\tb:(3,2)\tc:(1,2)\td(0,5)\n");
    scanf("%c",&ch);
    switch(ch){
        case "a": 
        score--;
        break;
        case 'b':
        score++;
        break;
        case 'c': case 'd':
        score--;
        break;
        default:
        printf(" Thanks For ur input");
    }
    printf("Ur score is %d",score);
    return 1;
} */
/*int main(){
    int a;
    int score=0;
    printf("What is the value of x for  which x^2 -5x +6 =0?\n 1:(3,4)\t 2:(3,2)\t 3:(1,2)\t 4(0,5)\n");
    scanf("%d",&a);
    switch(a){
        case 1: 
        score--;
        break;
        case 2:
        score++;
        break;
        case 3: case 4:
        score--;
        break;
        default:
        printf(" Thanks For ur input");
    }
    printf("Ur score is %d",score);
    return 1;} */