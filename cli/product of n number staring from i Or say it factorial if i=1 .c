#include<stdio.h>
#include<conio.h>
int main ()
{
    int i = 1;
    int product =i;
    int n ;


    printf("Enter the value of n \n");
    scanf("%d",&n);
    printf("Enter the value of i \n");
    scanf("%d",&i);
    while (i<=n){
        product = product * i;
        i = i + 1;


    }
    printf("The value of required product is %d ",product);
    getch();
    
}