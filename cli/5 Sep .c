/* Ma'am gave us to write a program asking input as any data type and user entered another type of data 
conio.h -> it's a header file having some predefined fn as console input output 
homework _-> to write a program by which we can find the data type of our input
1 byte = 8 bits 
so 4 byte = 32 bits 
so largest interger we can store in our c language is (2^31)-1 , which is equal to 2,147,483,647....
clrscr() -> it is used to clear the screen interface or previous data stored on terminal /output page 
Then ma'am wrote a program format of addition operation 
 */
// Here is the code 
/*#include<stdio.h>
int add(int a,int b){
    return a+b;

}
main (){
    int x, y;       // lets try with x&y instead of a&b
    printf("Enter these two numbers on which you want to perform the operation \n");
    scanf("%d %d",&x,&y);
    printf("Value of required sum is %d",add(x,y));

}
*/
// lets try this program again with defining add function before #include and see the result and comment out first program 
/*
int add(int a,int b){
    return a+b;

}
#include<stdio.h>

main (){
    int x, y;       // lets try with x&y instead of a&b
    printf("Enter these two numbers on which you want to perform the operation \n");
    scanf("%d %d",&x,&y);
    printf("Value of required sum is %d",add(x,y));

}
*/
/* After successful compiling and running the program we ccan conclude the we can easily define any function before header file input
again there is question that why do we use functions or define function ???
     int add(int a, int b)
     here add -> funtion name which we define 
     int -> return output data type
     (int a,int b) -> input data type of function we define   */
/*
homework solution section */  
/*#include<stdio.h>


int main(){
    
    char a[10],b[10];
    printf("Enter the value of a&b");
    scanf("%c %c",&a,&b);
    printf("value of a is %c",a);
    printf("value of b is %c",b);


}  */
// Practice part
// 4 Mathematics operation performed with the help of c language (addtion,subtraction,mutliply,division)
/*
int multiply(int a,int b){
    return a*b;
}
int division(int a,int b){
    return a/b;
}
int add(int a,int b){
    return a+b;
}
int subtraction(int a,int b){
    return a-b;
}
#include<stdio.h>
int main()
{   int x,y;
    printf("Enter the two numbers \n");
    scanf("%d %d",&x,&y);
       // just a try bt it working without scanning operation and giving direct all the operation results 
   /* char operation;
    printf("enter your desired operation \n");
    scanf("%c",&operation);
    if ("operation=+"){
        printf("The value of desired operation is %d \n",add(x,y));
    }
     if ("operation=-"){
        printf("The value of desired operation is %d ",subtraction(x,y));
    }
     if ("operation=*"){
        printf("The value of desired operation is %d ",multiply(x,y));
    }
     if ("operation=/"){
        printf("The value of desired operation is %d ",division(x,y));
    }
    */
   /*
     printf("The value of addition operation is %d \n",add(x,y));
      printf("The value of subtraction operation is %d \n",subtraction(x,y));
       printf("The value of multiply operation is %d \n",multiply(x,y));
        printf("The value of division operation is %d \n",division(x,y));
}   */
#include<stdio.h>
void data_type(){
    printf("\t\tData Type\n");
    printf("\tchar : character variable\n");
    printf("\tint: integer variable\n");
    printf("\tdouble float: floating point number\n");
    printf("\tshort long double: short,long and double precision floating points variables\n");
    printf("\tsigned unsigned: signed or unsinged integers\n");
    printf("\tsizeof(): returns size in bytes of any datatype\n");

    
}