#include<stdio.h>
int power(int x,int i){
    if(i==0)
        return 1;
    else
        return x*power(x,i-1);
}
int fact(int num){
    if(num == 0)
        return 1;
    else{
        return num*fact(num-1);
    }
}
double calculate_term(int n, double x){
    return power(-1, n/2) * power(x, n) / (double)fact(n);
}
int main(){
    int n;
    double num,sum = 0;
    printf("Enter value of x : ");
    scanf("%lf",&num);
    printf("Enter the value of n : ");
    scanf("%d",&n);
    for (int i = 1; i <= n; i += 2) {
        sum += calculate_term(i,num);
    }
    printf("Value of sum is : %lf ",sum);
}