/* #include<stdio.h>
void table(int num){
    int i=1;
    for(i=1;i<=10;i++){
        printf("%d*%d=%d\n",num,i,num*i);   
    }
    return NULL;
}
int main(){
    int num;
    printf("Enter the num \n");
    scanf("%d",&num);
   table(num);
   return 1; 
}  */
// fatorial program 
/* #include<stdio.h>
int factorial(int num){
    int i =1;
     int product=1;
    for(i=1;i<=num;i++){
        product=product*i;
    }
    printf("Factorial of num is %d\n",product);
    return 1;
}
int main(){
    int num;
    printf("Enter the num \n");
    scanf("%d",&num);
    factorial(num);
    return 1;
}  */
// sum of first n ntural numbers
#include<stdio.h>
void sum(int num){
    int i;
    int sum =0;
    for(i=1;i<=num;i++){
        sum =sum+i;
    }
    printf("Sum of first n natural numbers is %d \n",sum);
    return NULL;
}
int main(){
    int num;
    printf("Enter the num n\n");
    scanf("%d",&num);
    sum(num);
    return 1;
}