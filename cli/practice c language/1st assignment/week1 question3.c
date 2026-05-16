#include<stdio.h>
float simple_interest(int p,int r,int t){
    float SI=p*r*t/100;
printf("Amount of Simple Interest is %0.2f",SI);
return 1;
}

    int main(){
    float p,r,t;

printf("Enter principal amount , Time period and Rate of Interest\n" );
scanf("%f %f %f",&p,&r,&t);
simple_interest(p,r,t);


return 0;
}