#include<stdio.h>
    int calculate(int x,int y){
    printf("Sum is %d\nSubtraction is %d\nMultiplication is %d\n",x+y,x-y,x*y);
    return 0;
    }
    int main(){
    int a,b;
    printf("enter two no. 'a' & 'b'\n");
    scanf("%d %d",&a,&b);
    calculate(a,b);
return 0;
}