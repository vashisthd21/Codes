// #include<stdio.h>
// int sum(int *p,int *q){
//     int sum= *p + *q;
//     return sum;
// }
// int main(){
//     int a,b;
//     printf("Enter 1st Number \n");
//     scanf("%d",&a);
//     printf("Enter 2nd Number \n");
//     scanf("%d",&b);
//     printf("Sum of two number is : %d\n",sum(&a,&b));
//     return 0;
// }
#include<stdio.h>
int max(int *p,int *q){
    if(*p > *q)
    return 0;
    else 
    return 1;
}
int main(){
    int a,b;
    printf("Enter 1st Number \n");
    scanf("%d",&a);
    printf("Enter 2nd Number \n");
    scanf("%d",&b);
    int check = max(&a,&b);
    if(check==0){
        printf("%d is max between two numbers \n",a);
        }
        else
        printf("%d is max between two numbers \n",b);
}
