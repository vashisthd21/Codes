// Write a C program that displays the n terms of square natural numbers and their sum.
// 1 4 9 16 ... n Terms
// Test Data :
// Input the number of terms : 5
// Expected Output :
// The square natural upto 5 terms are :1 4 9 16 25
// The Sum of Square Natural Number upto 5 terms = 55
/*#include<stdio.h>
int main(){
    int num,sum=0;
    printf("Enter the number of terms: ");
    scanf("%d",&num);
    printf("The square natural upto %d terms are : ",num);
    for(int i=1;i<=num;i++){
        printf("%d ",i*i);
    }
    for(int i=1;i<=num;i++){
        sum+= i*i;
    }
    printf("\nThe Sum of Square Natural Number upto %d terms = %d\n",num,sum);  
}*/
/*Perfect number is a positive number which sum of all positive divisors excluding that number is equal to that number. For example 6 is perfect number since divisor of 6 are 1, 2 and 3.  Sum of its divisor is 1 + 2+ 3 = 6*/
/*#include <stdio.h>
int main()
{
  int n,i,sum;
//   int mn,mx;
  printf("Input the  number : ");
  scanf("%d",&n);
    sum = 0;
 printf("The positive divisor  : ");
    for (i=1;i<n;i++)
      {
      if(n%i==0)
         {
         sum=sum+i;
         printf("%d  ",i);
         }
       }
printf("\nThe sum of the divisor is : %d",sum);
    if(sum==n)
      printf("\nSo, the number is perfect.");
    else
      printf("\nSo, the number is not perfect.");
printf("\n");
}*/
// Pointer practice
/*#include<stdio.h>
void fun(int x,int y){
  x=x+6;
  y=y+6;
}
void fun1(int *p1,int *p2){
  *p1=*p1 +2;
  *p2=*p2 +5;
}
void swap(int *p,int *q){
  int temp = *p;
  *p=*q;
  *q=temp;
}
int main(){
  int x,y;
  printf("Enter value of x \n");
  scanf("%d",&x);
  printf("Enter value of y \n");
  scanf("%d",&y);
  fun(x,y);
  printf("%d %d",x,y);
  swap(&x,&y);
  printf("\n%d %d",x,y);
  fun1(&x,&y);
  printf("\n%d %d",x,y);
  swap(&x,&y);
  printf("\n%d %d",x,y);
}*/
// Factorial using recurssion
/*#include<stdio.h>
int factorial(int n){
  if(n>=0){
    if(n==1)
    return 1;
    if(n==0)
    return 1;
    return factorial(n-1)*n;
  }
  else 
  return 1;
}
int main(){
  int n;
  printf("Enter value of n \n");
  scanf("%d",&n);
  printf("Value of factorial is %d \n",factorial(n));
}*/
// Factorial using Iteration 
/*#include<stdio.h>
int factorial(int n){

  int product =1;
  for(int i=1;i<=n;i++){
    product*= i;
  }
  return product;

}
int main(){
  int num;
  printf("Enter value of n\n");
  scanf("%d",&num);
  printf("Value of factorial is %d \n",factorial(num));
}*/
#include<stdio.h>
void pass_by_value(int arr[],int size){
  for(int i=0;i<size;i++){
    arr[i]+=2;
  }
}
void change(int *p,int *q){
  for(int i =0;i<*q;i++){
    *p+=2;
    p++;
  }
}
void print(int *p,int *q){
  for(int i =0;i<*q;i++){
    printf("%d ",*p);
    p++;
  }
  printf("\n");
}
int main(){
  int size;
  printf("Enter the size of array\n");
  scanf("%d",&size);
  int arr[size];
  for(int i=0;i<size;i++){
    printf("arr[%d] = ",i);
    scanf("%d",&arr[i]);
  }
  pass_by_value(arr,size);
  print(&arr[0],&size);
  change(&arr[0],&size);
  print(&arr[0],&size);
}