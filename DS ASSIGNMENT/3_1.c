#include <stdio.h>
int power(int x,int i){
    if(i==0)
        return 1;
    else
        return x*power(x,i-1);
}
void input(int poly[100][2],int n){
    printf("Input Values for polynomial ---\n");
    for(int i=0;i<n;i++){
        printf("Enter exponent : ");
        scanf("%d",&poly[i][1]);
        printf("Enter coefficient : ");
        scanf("%d",&poly[i][0]);
    }
}
double evaluate(int poly[100][2],int n,double x){
    double sum = 0 ;
    for(int i=0;i<n;i++){
        double value = power(x,poly[i][1])*poly[i][0];
        sum += value ;
    }
    return sum;
}
int main(){
    int poly[100][2],terms;
    double x;
    printf("Enter no. of terms in polynomial : ");
    scanf("%d",&terms);
    input(poly,terms);
    printf("Enter the value of x : ");
    scanf("%lf",&x);
    double result = evaluate(poly,terms,x);
    printf("Value of polynomial at x=%.1lf is %.2lf \n",x,result);

}