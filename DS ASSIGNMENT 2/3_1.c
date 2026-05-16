#include <stdio.h>
typedef struct poly{
    int coeff,exp;
}poly;
int power(int x,int i){
    if(i==0)
        return 1;
    else
        return x*power(x,i-1);
}
void input_poly(poly poly[],int n){
    for(int i=0;i<n;i++){
        printf("Enter value of coefficient : ");
        scanf("%d",&poly[i].coeff);
        printf("Enter value of exponent : ");
        scanf("%d",&poly[i].exp);
    }
}
void display_poly(poly poly[],int n){
    printf("Polynomial is : ");
    for(int i=0;i<n;i++){
        printf("%dx^%d ",poly[i].coeff,poly[i].exp);
        if(i+1<n){
            printf("+ ");
        }
    }
    printf("\n");
}
float evaluate(poly poly[],int n,double x){
    float sum = 0 ;
    for(int i=0;i<n;i++){
        sum += power(x,poly[i].exp)*poly[i].coeff; 
    }
    return sum;
}
int main(){
    poly poly[100];
    int elements;
    float x;
    printf("Total terms in Polynomial = ");
    scanf("%d",&elements);
    input_poly(poly,elements);
    display_poly(poly,elements);
    printf("Enter the value of x : ");
    scanf("%f",&x);
    float value = evaluate(poly,elements,x);
    printf("Value of polynomial at x=%.1f is %.1f \n",x,value);
    return 0;
}