/*#include<stdio.h>
int factorial(int x){
    int product =1;
    for(int i=1;i<=x;i++){
        product*=i;
    }
    return product;
}
int main(){
    int n,r;
    printf("Enter value of n : \n");
    scanf("%d",&n);
    printf("Enter value of r : \n");
    scanf("%d",&r);
    if(n>r){
    int ncr = factorial(n)/(factorial(r)*factorial(n-r));
    printf("Value of %dC%d is: %d\n",n,r,ncr);
    }
    else
    printf("Not possible \n");
}*/
#include<stdio.h>
int factorial(int x){
    int product =1;
    for(int i=1;i<=x;i++){
        product*=i;
    }
    return product;
}
int main(){
    int n,r;
    printf("Enter value of n : \n");
    scanf("%d",&n);
    printf("Enter value of r : \n");
    scanf("%d",&r);
    if(n>r){
    int ncr = factorial(n)/(factorial(n-r));
    printf("Value of %dP%d is: %d\n",n,r,ncr);
    }
    else
    printf("Not possible \n");
}