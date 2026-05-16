#include<stdio.h>
#include<conio.h>
int main(){
    int i = 1;
    int sum = 0;
    int n;

    printf("Enter the value of n \n");
    scanf("%d",&n);
    while(i<=n){
        sum = sum + i;
        i=i+1;

    }
    printf("the value of sum is %i ",sum);
    
}