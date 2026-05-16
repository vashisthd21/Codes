// homework practice 1 ( integer is +/-)
/*  #include<stdio.h>
// char define(char +/-)
int main(){
    int a;
    printf("Enter ur integer value \n");
    scanf("%d",&a);
    if (a>0)
    printf("entered value is positive \n");
    else if (a<0)
    printf("entered valule is negative \n");
    else 
    printf("Entered value is zero");
    return 1;
}
*/
// homework practice 2 ( to check integer even/odd)
/*  #include<stdio.h>
int main(){
    int a;
    int b = 2;

    printf("Enter ur integer value \n");
    scanf("%d",&a);
    if (a%b==0)
    printf("a is an even integer \n"); 
    else if (a%b==1)
    printf("a is an odd integer \n");
    else
    printf("u entered a negative value \n");
    return 1;
}     */
// homework practice 3  (income tax calculator )
/*
#include<stdio.h>
float tax(float salary){
    if (salary<300000)
    return 0;
    else if (salary>=300000&&salary<500000){
        float amount=0.05*salary;
        return amount;}
    else if (salary>=300000&&salary<500000){
        float amount=0.05*salary;
        return amount;}
    else if (salary>=500000&&salary<900000){
        float amount=0.10*salary;
        return amount;}
    else if (salary>=900000&&salary<1500000){
        float amount=0.20*salary;
        return amount;}
     else if (salary>1500000){
        float amount=0.30*salary;
        return amount;}
        else {
            printf("There is an error \n");
        }
           return 1.0;
}
int main(){
    float annual_salary;
    printf("Enter ur annual salary amount \n");
    scanf("%f",&annual_salary);
    printf("U have to pay the amount in tax is %f",tax(annual_salary));

    return 1;

}    */
// homework practice 4 (program run until an odd number is entered ) nhi bnna bhai
/*#include<stdio.h>
void odd_call(int num){
    if (num%2==0){
        int a;
        printf("Number is odd enter again \n");
        scanf("%d",&a);
        // if (a%2==0)
        // return odd_call;

    }
    else 
    printf("operation is complete ");
    
}
int main (){
    int x;
    void odd_call(int x);
    return 1;
}   */
// problem 1 (if else cases) write a c program to find maximum between two numbers
/*#include<stdio.h>
int main(){
    int a,b;
    printf("Enter value of 'a' \n");
    scanf("%d",&a);
    printf("Enter value of 'b' \n");
    scanf("%d",&b);
    if (a>b)
    printf("'a' have max integer value than 'b' \n");
    else 
    printf("'b' have max integer value than 'a' \n");
    return 1; 
}    */
// write a C program to check wheather a number is divisible by 5 and 11 or not
/*         #include<stdio.h>
int main (){
    int a ;
    printf("Enter the value of integer 'a' \n");
    scanf("%d",&a);
    if (a%11==0&&a%5==0){
        printf("integer a is divisible by both 11&5(55) \n");

    }
    else if  (a%11==0){
        printf("integer a is only divisible by 11 \n");
    }
    else if  (a%5==0){
        printf("integer a is only divisible by 5 \n");
    }
    else {
        printf("integer a is not divisible by neither 11 nor 5 \n");
    } 
    return 1;

}  */
// Write a C program to input month number and print number of days in that month 
/*    #include<stdio.h>
int days(int month){
    if (month==1)
    return 31;
    else if (month==2)
    return 28,29;
    else if (month==3)
    return 31;
    else if (month==4)
    return 30;
    else if (month==5)
    return 31;
    else if (month==6)
    return 30;
    else if (month==7)
    return 31;
    else if (month==8)
    return 31;
    else if (month==9)
    return 30;
    else if (month==10)
    return 31;
    else if (month==11)
    return 30;
    else if (month==12)
    return 31;
    else 
    printf("You entered any wrong month number \n");
    return 1 ;
}
int main(){
    int month;
    printf("Enter the month no. for which u want to know the no. of days \n");
    scanf("%d",&month);
    printf("The no. of days in this month is %d",days(month));
    return 1;
}   */
// Write a C program to input angle of a triangle and check whether triangle is valid or not
// #include<stdio.h>
/*   int triangle(float angle){
    float angle1,angle2,angle3;
    if(angle1+angle2+angle3==180){
        printf("This triangle is possible \n");}
    else if (angle1,angle2,angle==180){
        printf("This is never possible n");
    }  
    else 
    printf("Entered deatils have some error or the given triangle is not possible \n");
    return 1;
}   */
/*
int main(){
    float angle1,angle2,angle3;
    printf("Enter first angle \n");
    scanf("%f",&angle1);
    printf("Enter second angle \n");
    scanf("%f",&angle2);
    printf("Enter third angle \n");
    scanf("%f",&angle3);
    if(angle1+angle2+angle3==180){
        printf("This triangle is possible \n");}
    else if (angle1,angle2,angle3==180){
        printf("This is never possible n");
    }  
    else 
    printf("Entered deatils have some error or the given triangle is not possible \n");
    return 1;
} */ // this program giving incorrect soln. when one of the angle is 180&  left two are 0



// Write a C program to input all sides of a triangle and check whether triangle is valid or not   
// #include<stdio.h>
/*int triangle(float side){
    float side1,side2,side3;
    if ((side1+side2)>side3&&side2+side3>side1&&side1+side3>side2){
        printf("this triangle is possible by side rule \n");
    }
    else 
    printf("This triangle is not possible \n");
    return 1;
}*/  // function to shi likh diya but main me isko call krna nahi aata abhi
/*
int main(){
    float side1,side2,side3;
    printf("Enter ur sides \n");
    scanf("%f %f %f",&side1,&side2,&side3);
    // float side1,side2,side3;
    if ((side1+side2)>side3&&side2+side3>side1&&side1+side3>side2){
        printf("this triangle is possible by side rule \n");
    }
    else 
    printf("This triangle is not possible \n");
    return 1;
}  */
// C program to check alphabet, digit or special character 
#include<stdio.h>
int main(){
    char ch ;
    printf("Enter ur desired character \n");
    scanf("%c",&ch);
    if (ch>='a'&&ch<='z'){
        printf("%c is a alphabet \n",ch);
    }
    else if(ch>='A'&&ch<='Z'){
        printf("%c is a alphabet \n",ch);
    }
    else if (ch<=0&&ch>=9){
        printf("%c is a digit or numerical value \n",ch);
    }
    else {
        printf("%c is a special character \n",ch);

    }
    return 1;
} // error - it shows digit in special category
