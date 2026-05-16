#include<stdio.h>
int power(int x,int i){
    int value=1;
    for(int k =1;k<=i;k++){
        value = value *x;
    }
    return value;
}
int fact(int num){
    int value = 1;
    for(int i=1;i<=num;i++){
        value = value * i;
    }
    return value;
}
double calculate(int n, double x){
    return power(-1, n/2) * power(x, n) /fact(n);
}
int main(){
    int n;
    double num,sum = 0;
    printf("Enter value of x : ");
    scanf("%lf",&num);
    printf("Enter the value of n : ");
    scanf("%d",&n);
    for (int i = 1; i <= n; i += 2) {
        sum += calculate(i,num);
    }
    printf("Value of sum is : %lf ",sum);
}