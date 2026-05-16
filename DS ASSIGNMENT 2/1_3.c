#include<stdio.h>
#include<math.h>
int factorial(int num){
    if(num==0)
        return 1;
    else
        return num*factorial(num-1);
}
float evaluate(int n,float num){
    float sum  = 0;
    for (int i = 1; i <= n; i += 2) {
        sum += pow(-1,i/2) * pow(num,i) / factorial(i);
    }
    return sum;
}
int main(){
    int n;
    printf("Enter the value of n : ");
    scanf("%d",&n);
    float x;
    printf("Enter the value of x : ");
    scanf("%f",&x);
    float sum = evaluate(n,x);
    printf("%f",sum);
}