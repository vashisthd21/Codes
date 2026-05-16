// Deepak Vashisth
//  Program 1 (using only if)
//   #include<stdio.h>
// int compare(int a,int b){
//     if (a>b){
//         int c=a+b;
//         printf("Required value is %d\n",c);
//     }
//     if (a<b){
//     int d=b-a;
//     printf("Required value is %d\n",d);
//     }
//     return 0;
// }
// int main(){
//     int a,b;
//     printf("Enter value of a & b \n");
//     scanf("%d %d",&a,&b);
//     compare(a,b);
//     return 0;
// }   
// //  problem 1(using if-else)
// #include<stdio.h>
// int compare(int a,int b){
//     // int a,b;
//     if (a>b){
//         int c=a+b;
//         printf("Required value is %d\n",c);
//     }
//     else if (a<b){
//     int d=b-a;
//     printf("Required value is %d\n",d);
//     }
//     else {
//         printf("No results for these enteries \n");
//     }
   
//     return 0;
// }
// int main(){
//     int a,b;
//     printf("Enter value of a & b \n");
//     scanf("%d %d",&a,&b);
//     compare(a,b);
//     return 0;
// }  
// // program 2 (Find max out of 3 distinct using if-else and && operator)
//   #include<stdio.h>
// void compare_num(int a,int b,int c){
//     if(a>b&&a>c)
//     printf("a has max integer value among them \n");
//     else if (b>a&&b>c)
//     printf("b has max integer value among them \n");
//     else if(c>a&&c>b)
//     printf("c has max integer value among them \n");
//     // return NULL;
// }
// int main(){
//     int x,y,z;
//     printf("Enter your 3 integers \n");
//     scanf("%d %d %d",&x,&y,&z);
//     compare_num(x,y,z);
//     return 1;
// }   
// // program 2 by using multiple if-else instead of && operator 
//  #include<stdio.h>
// void compare_num(int a,int b,int c){
//  if(a>b){
//     if(a>c)
//     printf("a has max integer value among them \n");
//     else 
//     printf("c has max integer value among them \n");
//  }
//  if(b>a){
//     if(b>c)
//     printf("b has max integer value among them \n");
//     else 
//     printf("c has max integer value among them \n");
//  }
// }
// int main(){
//     int x,y,z;
//     printf("Enter your 3 integers \n");
//     scanf("%d %d %d",&x,&y,&z);
//     compare_num(x,y,z);
//     return 1;
// } 
// 
 #include<stdio.h>
void compare_max(int a,int b,int c){
 if(a>b){
    if(a>c)
    printf("a has max integer value among them \n");
    else 
    printf("c has max integer value among them \n");
 }
 if(b>a){
    if(b>c)
    printf("b has max integer value among them \n");
    else 
    printf("c has max integer value among them \n");
 }
}
void compare_min(int a,int b,int c){
 if(a<b){
    if(a<c)
    printf("a has min integer value among them \n");
    else 
    printf("c has min integer value among them \n");
 }
 if(b<a){
    if(b<c)
    printf("b has min integer value among them \n");
    else 
    printf("c has min integer value among them \n");
 }
 }
int main(){
    int x,y,z;
    printf("Enter your 3 integers \n");
    scanf("%d %d %d",&x,&y,&z);
    compare_max(x,y,z);
    compare_min(x,y,z);
    return 0;
} 

/*
// roots of quadratic equation 
#include<stdio.h> 
#include<math.h>
int roots(int a,int b,int c){
    float root1 ,root2 ;
    if ((b*b)-(4*a*c)>=0){
        printf("Roots are real and distinct \n");
        float r = sqrt((b*b)-(4*a*c));
        root1 = -b/2*a +r/2*a;
        root2 = -b/2*a -r/2*a;
        printf ("The first root is %.5f \n The second root is %.5f ",root1,root2);
    }
    else if((b*b)-(4*a*c)==0){
        printf("Roots are real and equal \n");
        // float r = sqrt((b*b)-(4*a*c));
        root1 = -b/2*a;
        root2 = -b/2*a;
        printf ("The first root is %.5f \n The second root is %.5f ",root1,root2);
    } 
    else if((b*b)-(4*a*c)<0){
        printf("Roots are imaginary \n");
        float r = sqrt(-(b*b)+(4*a*c));
        float r1,r2;
        root1 = -(b/2*a) ;
        r1= r/2*a;
        root2 = -(b/2*a) ;
        r2= -r/2*a;
        // Type 'i' as a symbol of iota because I don't know how to use complex function of mathematics in c language
        printf ("The first root is %.5f +i(%.5f) \n The second root is %.5f +i(%.5f) ",root1,r1,root2,r2);
    }
    else 
    printf("There may be some errors in ur input \n");
   return 0;  
}
int main(){
    int a,b,c;
    printf("enter the values for coefficients a,b & c respectively\n");
    scanf("%d %d %d",&a,&b,&c);
    printf("Your quad eq. is %d pow(x,2)+ %dx +%d \n",a,b,c);
    roots(a,b,c);
    return 0;
} */  
// factorial of a number
#include<stdio.h>
int factorial(int n){
    if(n>0){
    int i=1;
    int product =1;
    for(;i<=n;i+=1){
        product = product*i;
    }
    printf("Value of n factorial is %d \n",product);
    return 0;
    }
    else if(n==0){
        printf("Value of factorial is zero\n");
    }
    else 
    printf("Factorial doesn't exist \n");
}
int main(){
    int n;
    printf("Enter the value of n\n");
    scanf("%d",&n);
    factorial(n);
    return 0;
}  
// '*'pattern printing problem 
#include<stdio.h>
void pattern(int n){
    int i=1;
    for(;i<=n;i+=1){
        for (int j=1;j<=i;++j){
            printf("* ");
        }
        printf("\n");
    }
}
int main(){
    int n;
    printf("Enter the value of n \n");
    scanf("%d",&n);
    pattern(n);
    return 0;
} 
// difficult problems (problem 5 of week 2)
/*  #include<stdio.h>
void compare_max(int a,int b,int c,int d){
 if(a>b){
    if(a>c){
        if(a>d)
        printf("a has max value among these \n");
        else
        printf("d has max value among these \n");
    }
 }
 if(b>a){
    if(b>c){
        if(b>d)
        printf("b has max value among these \n");
        else
        printf("d has max value among these \n");
    } 
 }
 if(c>a){
    if(c>b){
        if(c>d)
        printf("c has max value among these \n");
        else
        printf("d has max value among these \n");
    } 
 }

}
int main(){
    int w,x,y,z;
    printf("Enter your 4 integers \n");
    scanf("%d %d %d %d",&w,&x,&y,&z);
    compare_max(w,x,y,z);
    return 0;
    }  */

/* New week 5 practice 
 Read a date as collection of 3 integers (d,m,y). Using switch-case, 
 display date in format: 15th Aug, 2022, if inputs given were 15, 8, 2022*/
 /*#include<stdio.h>
 void calender(int d,int m,int y){
    if(d==1||d==11||d==21||d==31){
  switch (m)
  {
 case 1: printf("%dst January , %d ",d,y) ;
 break;
 case 2: printf("%dst February , %d ",d,y) ;
 break;
 case 3: printf("%dst March , %d ",d,y) ;
 break;
 case 4: printf("%dst April , %d ",d,y) ;
 break;
 case 5: printf("%dst May , %d ",d,y) ;
 break;
 case 6: printf("%dst June , %d ",d,y) ;
 break;
 case 7: printf("%dst July , %d ",d,y) ;
 break;
 case 8: printf("%dst August , %d ",d,y) ;
 break;
 case 9: printf("%dst September , %d ",d,y) ;
 break;
 case 10: printf("%dst October , %d ",d,y) ;
 break;
 case 11: printf("%dst November , %d ",d,y) ;
 break;
 case 12: printf("%dst December , %d ",d,y) ;
 break;
 default :
 printf("error");
  }
    }
    else if(d==2||d==12||d==22){
  switch (m)
  {
 case 1: printf("%dnd January , %d ",d,y) ;
 break;
 case 2: printf("%dnd February , %d ",d,y) ;
 break;
 case 3: printf("%dnd March , %d ",d,y) ;
 break;
 case 4: printf("%dnd April , %d ",d,y) ;
 break;
 case 5: printf("%dnd May , %d ",d,y) ;
 break;
 case 6: printf("%dnd June , %d ",d,y) ;
 break;
 case 7: printf("%dnd July , %d ",d,y) ;
 break;
 case 8: printf("%dnd August , %d ",d,y) ;
 break;
 case 9: printf("%dnd September , %d ",d,y) ;
 break;
 case 10: printf("%dnd October , %d ",d,y) ;
 break;
 case 11: printf("%dnd November , %d ",d,y) ;
 break;
 case 12: printf("%dnd December , %d ",d,y) ;
 break;
 default :
 printf("error");
  }
    }
    else if(d==3&&d==13&&d==23){
  switch (m)
  {
 case 1: printf("%drd January , %d ",d,y) ;
 break;
 case 2: printf("%drd February , %d ",d,y) ;
 break;
 case 3: printf("%drd March , %d ",d,y) ;
 break;
 case 4: printf("%drd April , %d ",d,y) ;
 break;
 case 5: printf("%drd May , %d ",d,y) ;
 break;
 case 6: printf("%drd June , %d ",d,y) ;
 break;
 case 7: printf("%drd July , %d ",d,y) ;
 break;
 case 8: printf("%drd August , %d ",d,y) ;
 break;
 case 9: printf("%drd September , %d ",d,y) ;
 break;
 case 10: printf("%drd October , %d ",d,y) ;
 break;
 case 11: printf("%drd November , %d ",d,y) ;
 break;
 case 12: printf("%drd December , %d ",d,y) ;
 break;
 default :
 printf("error");
  }
    }
   else if(d>=4||d<=10||d>=14||d<=20||d>=24||d<=30){
  switch (m)
  {
 case 1: printf("%dth January , %d ",d,y) ;
 break;
 case 2: printf("%dth February , %d ",d,y) ;
 break;
 case 3: printf("%dth March , %d ",d,y) ;
 break;
 case 4: printf("%dth April , %d ",d,y) ;
 break;
 case 5: printf("%dth May , %d ",d,y) ;
 break;
 case 6: printf("%dth June , %d ",d,y) ;
 break;
 case 7: printf("%dth July , %d ",d,y) ;
 break;
 case 8: printf("%dth August , %d ",d,y) ;
 break;
 case 9: printf("%dth September , %d ",d,y) ;
 break;
 case 10: printf("%dth October , %d ",d,y) ;
 break;
 case 11: printf("%dth November , %d ",d,y) ;
 break;
 case 12: printf("%dth December , %d ",d,y) ;
 break;
 default :
 printf("error");
  }
    }
   else 
   printf("There is some error in ur input \n");
 }
 int main(){
    int d,m,y;
    printf("Enter date in num \n");
    scanf("%d",&d);
    printf("Enter month (in num)\n");
    scanf("%d",&m);
    printf("Enter year \n");
    scanf("%d",&y);
    calender(d,m,y);
 } */
// /* runs successfully in every case
// #include<stdio.h>
// void num(int x){
//     int a,b,c,d;
//     a=x/1000;
//     int y=x%1000;
//     b=y/100;
//     int z=y%100;
//     c=z/10;
//     d=z%10;
//     switch (a){
//         case 0: printf(" ");
//         break;
//         case 1: printf("one thousand ");
//         break;
//         case 2: printf("two thousand ");
//         break;
//         case 3: printf("three thousand ");
//         break;
//         case 4: printf("four thousand ");
//         break;
//         case 5: printf("five thousand ");
//         break;
//         case 6: printf("six thousand ");
//         break;
//         case 7: printf("seven thousand ");
//         break;
//         case 8: printf("eight thousand ");
//         break;
//         case 9: printf("nine thousand ");
//         break;
//     }
//     switch (b){
//         case 0: printf(" ");
//         break;
//         case 1: printf("one hundred ");
//         break;
//         case 2: printf("two hundred ");
//         break;
//         case 3: printf("three hundred ");
//         break;
//         case 4: printf("four hundred ");
//         break;
//         case 5: printf("five hundred ");
//         break;
//         case 6: printf("six hundred ");
//         break;
//         case 7: printf("seven hundred ");
//         break;
//         case 8: printf("eight hundred ");
//         break;
//         case 9: printf("nine hundred ");
//         break;
//     }
//     switch (c){
//         case 0: printf(" ");
//         break;
//        case 1: switch(d){
//         case 0: printf(" ");
//         break;
//         case 1: printf("eleven ");
//         break;
//         case 2: printf("twelve ");
//         break;
//         case 3: printf("thirteen ");
//         break;
//         case 4: printf("fourteen ");
//         break;
//         case 5: printf("fifteen ");
//         break;
//         case 6: printf("sixteen ");
//         break;
//         case 7: printf("seventeen ");
//         break;
//         case 8: printf("eightteen ");
//         break;
//         case 9: printf("nineteen ");
//         break;
//     }
//         break;
//         case 2: printf("twenty ");
//         break;
//         case 3: printf("thirty ");
//         break;
//         case 4: printf("forty ");
//         break;
//         case 5: printf("fifty ");
//         break;
//         case 6: printf("sixty ");
//         break;
//         case 7: printf("seventy ");
//         break;
//         case 8: printf("eighty ");
//         break;
//         case 9: printf("ninty ");
//         break;
//     }
//     if(c==1){
//         printf(" ");
//     }
//     else {
//     switch (d){
//         case 0: printf(" ");
//         break;
//         case 1: printf("one ");
//         break;
//         case 2: printf("two ");
//         break;
//         case 3: printf("three ");
//         break;
//         case 4: printf("four ");
//         break;
//         case 5: printf("five ");
//         break;
//         case 6: printf("six ");
//         break;
//         case 7: printf("seven ");
//         break;
//         case 8: printf("eight ");
//         break;
//         case 9: printf("nine ");
//         break;
//     }}
// }
// int main (){
//     int x;
//     printf("Enter num (max 4 Digit integer) \n");
//     scanf("%d",&x);
//     num(x);
//     return 0;
//     }
    // Using loop, find sum of digits of a given number. Number will be read as integer. Use do-while loop for this.
// #include<stdio.h>
// void sum_of_digit(int x){
//     int a=x/1000;
//     int b=x%1000;
//     int c=b/100;
//     int d=c%100;
//     int e=d/10;
//     int f=d%10;
//     int sum = a+c+e+f;
//     printf("sum of digits of number is %d",sum);

// }
// int main(){
//     int x;
//     printf("Enter num \n");
//     scanf("%d",&x);
//     sum_of_digit(x);
//     return 0;
// }
// Alphabate pattern
/*#include<stdio.h>
void pattern(int n){
   int i,j,space;
   for(i=1;i<=n;i++){
    for(space=1;space<=(n-i);space++){
        printf(" ");
    }
    for(j=1;j<=(2*i)-1;j++){
        printf("%c",64+j);
    }
printf(" \n");
   }
   
}
int main (){
    int n;
    printf("Enter n for number of lines\n");
    scanf("%d",&n);
    pattern(n);
    return 0;
}*/
// // pattern using numbers
// #include<stdio.h>
// void pattern(int n){
//    int i,j,space;
   
//    for(i=1;i<=n;i++){
//     for(space=1;space<=(n-i);space++){
//         printf(" ");
//     }
//     for(j=1;j<=(2*i)/2-1/2;j++){
//         int x=j%10;
//         printf("%d",x);
//     }
//     for(j=i-1;j>=1;j--){
//         int x=j%10;
//         printf("%d",x);
//     }
// printf(" \n");
//    }
   
// }
// int main (){
//     int n;
//     printf("Enter n for number of lines\n");
//     scanf("%d",&n);
//     pattern(n);
//     return 0;
// } 
// simple calculator 
/*#include<stdio.h>
int calculator(int a,int b,char op){
    
    switch (op){
        case '+':
        printf("%d",a+b);
        case '-':
        printf("%d",a-b);
        case '*':
        printf("%d",a*b);
        case '/':
        printf("%d",a/b);
        default :
        printf("Error \n");
    }
    return 0;
}
int main(){
    int a,b;
    printf("Enter two numbers as 'a'&'b'\n");
    scanf("%d %d",&a,&b);
    char op;
    printf("Enter the operation you want to perform \n");
    scanf("%c",&op);
    calculator(a,b,op);
    return 0;

}*/
//(Checking number is wether prime or not)
/*#include<stdio.h>
void prime(int n){
    int num=0;
    for(int i=2;i<n;i++){
        if(n%i==0){
        printf("Number is composite \n");
        num=1;
        break;
        }   
    }
    if(num==0)
    printf("nummber is prime \n");
}
int main(){
    int n;
    printf("enter n \n");
    scanf("%d",&n);
prime(n);
return 1;
} */