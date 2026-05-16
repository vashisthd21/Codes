#include<stdio.h>
int main()
{
    float a,b;
    float c;
    char operation;
    printf("Enter the first number: ");
    scanf("%f", &a);
    printf("\n");
    printf("Enter the second number: ");
    scanf("%f",&b);
    printf("\n");
    /*printf("Choose an operator (+,-,*,/)");
    scanf ("%c",&operation); */

    printf("Enter the operation which u want to perform ");
    scanf("%c",&operation);
    if(operation=='+'){
        c=a+b;
        printf("the value of required thing is : ");
        printf("%f",c);

    }
    else if (operation=='-'){
        c=a-b;
        printf("the value of required thing is : ");
        printf("%f",c);

    }
    else if (operation=='*'){
        c=a*b;
        printf("the value of required thing is : ");
        printf("%f",c);

    }
    else if (operation=='/'){
        c=a/b;
        printf("the value of required thing is : ");
        printf("%f",c);

    }


}