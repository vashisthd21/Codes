#include<stdio.h>
void swap(int *p,int *q){
    int temp = *p;
    *p = *q;
    *q = temp;
}
int main(){
    int a,b;
    printf("Enter 1st Number \n");
    scanf("%d",&a);
    printf("Enter 2nd Number \n");
    scanf("%d",&b);
    swap(&a,&b);
    printf("1st number is %d & 2nd number is %d\n",a,b);
}