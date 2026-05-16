/*#include<stdio.h>
void change(int n,int m){
 int temp=n;
 n=m;
 m=temp;
 printf("n is %d , m is %d\n",n,m);
}
void change_p(int *n,int *m){
 int temp=*n;
 *n=*m;
 *m=temp;
}
int main(){
int n,m;
printf("Enter value ");
scanf("%d %d",&n,&m);
change(n,m);
printf("n is %d , m is %d\n",n,m);
change_p(&n,&m);
printf("n is %d , m is %d\n",n,m);
}*/
/*#include<stdio.h>
// int sum(int digit){
//     if(digit==0)
//     return 0;
//     else
//     return (digit%10 + sum(digit/10));
// }
int sum(int digit){
    int sum1 =0;
    if(digit==0)
    return 0;
    int num = digit%10;
    sum1+=num;
    return sum1+sum(digit/10);
}
int main(){
    int digit;
    printf("Enter 5 digit num \n");
    scanf("%d",&digit);
    printf("Sum is %d\n",sum(digit));
}*/
#include<stdio.h>
int factorial(int n){
    if(n==0)
    return 1;
    if(n==1)
    return 1;
    else
    return n*factorial(n-1);
}
int main(){
int n;
printf("Enter number:\n");
scanf("%d", &n);
printf("Value of factorial of %d is %d\n",n,factorial(n));
    return 0;
}