// maam give homework to find the use of <conio.h> ,
// what is the largest interger we can store in our c language (or in a program)
// about variable and data type , clrscr(), getch(), 
#include<stdio.h>
#include<conio.h>  // iss header file ka ky use hota h ?
int main (){
    //clrscr() - What is the use of this function & why it is showing error while compiling 
    float a,b ;      // variable declartion 
    printf("Enter the value of first number 'a'\n");    // computer is requesting the first input from the user or it is a print function                          
    scanf("%f",&a);                                     // user is giving the first input in the form of float 
    printf("Enter the value of second number 'b'\n");   // again computer is requesting input for the second choice 
    scanf("%f",&b);                                     // user is giving the second input in the form of float 
    float x;         // variable declartion 
    x= a*b/2;        // defining the formula by which we want to do our calculations (we also define this formula when we defining the float x)
    // float x=a*b/2;
    printf("The required value of x is %f ", x) ;       // printing the final required result of the program
    return 0;        // why this is required because result is appearing by using it or without using it ??



}


// A program is must be designed in such a way that it is reusable , generic , scalable ... 
// the main question of today's class is what is a C varibale ?
/*     int main ();
int -> it is a output format 
main -> it is a function we define .... ()-> input format
we us void main(); -> when func. return nothing or null
 


*/
