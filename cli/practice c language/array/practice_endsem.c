/*#include<stdio.h>
int main(){
    int row,col;
    printf("Enter the number of rows : ");
    scanf("%d",&row);
    printf("Enter the number of column : ");
    scanf("%d",&col);
    float r0,rn;
    printf("Enter value of row 0 : ");
    scanf("%f",&r0);
    printf("Enter value of row %d : ",row);
    scanf("%f",&rn);
    float add = (rn - r0)/(row-1);
    
    for(int i=0;i<row;i++){
        int a = r0 + (i*add);
        for(int j=0;j<col;j++){
            printf("%d ",a);
        }
        printf("\n");
    }
}*/
/*#include<stdio.h>
void pattern(int n){
    
    if(n==1){
       
    }
    else if(n%2==1){
        int a = (3*n) + 1;
        printf("%d ",a);
        return pattern(a);
    }
    else if(n%2==0){
        int b = n/2;
        printf("%d ",b);
        return pattern(b);
    }
}
int main(){
    int n;
    printf("Input any number (+ve) to start for Hailstone Sequence : ");
    scanf("%d",&n);
    printf("Hailstone Sequence is : %d ",n);
    pattern(n);
}*/
/*#include<stdio.h>
int main(){
    int j=7,k=9,l=10;
    int arr1[7]= {2,5,3,4,7,2,8};
    int arr2[9]= {9,5,3,5,6,7,1,5,9};
    int arr3[10]= {6,7,7,3,3,5,1,4,6,7};
    int i=0;
    int a =1;
    for(i=0;i<10;){
        
        for(int x=i;x<i+a;x++){
            if(x<j){
                printf("%d ",arr1[x]);
            }
            if(x>=j){
                break;
            }
        }
        for(int y=i;y<i+a;y++){
            if(y<k){
                printf("%d ",arr2[y]);
            }
            if(y>=k){
                break;
            }
        }
        for(int z=i;z<i+a;z++){
            if(z<l){
                printf("%d ",arr3[z]);
            }
            if(z>=l){
                break;
            }
        }
        i=i+a;
        a++;
}
}*/
/*#include<stdio.h>
int main(){
    int n ;
    printf("Enter a number \n");
    scanf("%d",&n);
    if(n<20&&(n%2==0)){
        n=n+2;
        printf("Final Result : %d",n);
    }
    else if(n>20&&(n%2==0)){
        n=n+1;
        printf("Final Result : %d",n);
    }
    else 
    printf("Final Result : %d",n);
}*/
/*#include<stdio.h>
int main(){
    int n;
    printf("Enter number \n");
    scanf("%d",&n);
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
            if((i+j)<=5){
                printf(" ");
            }
            else 
            printf("*");
        }
        printf("\n");
    }
}*/
/*#include<stdio.h>
int factorial(int n){
    if(n==1)
    return 1;
    else 
    return n*factorial(n-1);
}
int  main(){
    int n;
    printf("Enter a number \n");
    scanf("%d",&n);
    int fact= factorial(n);
    printf("Value of Factorial of %d is %d .",n,fact);
}*/
/*#include<stdio.h>
int main(){
    int a,b,c;
    printf("Enter value of a: ");
    scanf("%d",&a);
    printf("Enter value of b: ");
    scanf("%d",&b);
    printf("Enter value of c: ");
    scanf("%d",&c);
    if(a>b){
        if(a>c){
            printf("%d has maximum value among them ",a);
        }
        else
        printf("%d has maximum value among them ",c);
    }
    if(b>a){
        if(b>c){
            printf("%d has maximum value among them ",b);
        }
        else
        printf("%d has maximum value among them ",c);
    }
}*/
/*#include<stdio.h>
void display(int row,int col,int arr[][col]){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
void input(int row,int col,int arr[][col]){
    int i,j;
    for(i=0;i<row;i++){
        for(j=0;j<col;j++){
            printf("Enter element for [%d][%d] :\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
}
void multiply(int r1,int r2,int c1,int c2,int arr1[][c1],int arr2[][c2]){
    int mul[r1][c2];
    int i,j,k;
    for(i=0;i<r1;i++) {
        for (j = 0; j < c2; j++) {  
            mul[i][j] = 0;
            for (k = 0; k < r2; k++){
            mul[i][j] += arr1[i][k] * arr2[k][j];
            }
        }
    }
    display(r1,c2,mul);
}
int main(){
    int r1,r2,c1,c2;
    printf("Enter row 1 & col 1 \n");
    scanf("%d %d",&r1,&c1);
    printf("Enter row 2 & col 2 \n");
    scanf("%d %d",&r2,&c2);
    int arr[r1][c1],brr[r2][c2];
    //Checking the compatibility of matrices to perform multiplication
    if(c1!=r2){
        printf("Multiplication is not possible \n");
    }
    else {
        input(r1,c1,arr);
        input(r2,c2,brr);
        multiply(r1,r2,c1,c2,arr,brr);
    }
    return 0;
}*/
// #include<stdio.h>
// #include<string.h>
// int main(){
//     char str[50];
//     printf("Enter a string : ");
//     scanf("%s",str);
//     printf("%s",str);
//     int length = strlen(str);
//     printf("Length of string is %d ",length);
//
// #include<stdio.h>
// int main(){
//    int a,b;
//    printf("enter the values for a and b:");
//    scanf("%d%d",&a,&b);
//    printf("value of a=%d and b=%d before swap",a,b);
//    a= a^b;
//    b= a^b;
//    a= a^b;
//    printf("value of a=%d and b=%d after swap",a,b);
//    return 0;
// }
/*#include <stdio.h>
#include<string.h>
int main(){
  char str[50];
  printf("Enter a character\n");
  gets(str);
  int length= strlen(str);
  for(int i=0;i<=length;i++){
    if(str[i]>=65 && str[i]<=91)
  {
    printf("%c",str[i]+32);
  }
  else if(str[i]>=97 && str[i]<=122)
  printf("%c",str[i]-32);
  else 
  printf("%c",str[i]);
}
}*/
/*#include <stdio.h>
#include<string.h>
int sumOfASCII(char str[50]){
    int length = strlen(str);
    int arr[length];
    for(int i=0;i<length;i++){
        arr[i]=str[i];
    }
    int ascii_sum = 0;
    for(int i=0;i<length;i++){
        ascii_sum+= arr[i];
    }
    return ascii_sum;
}
int main(){
    char str[50];
  printf("Enter a character\n");
  gets(str);
  int sum = sumOfASCII(str);
  printf("\nSum of ASCII value is %d",sum);
}*/
// #include<stdio.h>
// #define MAX_rows 10
// #define MAX_cols 10
// void transpose_new(int original[MAX_rows][MAX_cols],int rows,int cols,int result[MAX_rows][MAX_cols]){
// 	int i,j;
// 	for(i=0;i<rows;i++){
// 		for(j=0;j<cols;j++){
// 			result[j][i]=original[i][j];
// 		}
// 	}
// }

// void transpose_itself(int matrix[MAX_rows][MAX_cols],int rows,int cols){
// int temp,i,j;
// 	for(i=0;i<rows;i++){
// 		for(j=i+1;j<cols;j++){
// 			 temp=matrix[i][j];
// 			matrix[i][j]=matrix[j][i];
// 			matrix[j][i]=temp;
// 		}
// 	//	printf("\n");
// 	}
// }
// void display_row(int matrix[MAX_rows][MAX_cols],int rows,int cols){
//  int i,j;
//  	for(i=0;i<rows;i++){
// 		for(j=0;j<cols;j++){
// 			printf("%d ",matrix[i][j]);
// 					}
// 					printf("\n");
// }
// }
// int main(){
// int rows,cols;
// printf("enetr the number of rows:");
// scanf("%d",&rows);
// printf("enetr the number of  cols:");
// scanf("%d",&cols);
 
//  int i,j;
//  int OGmatrix[MAX_rows][MAX_cols];
//  for(i=0;i<rows;i++){
//  for(j=0;j<cols;j++){
//  	printf("Eneter the elements %d %d : \n",i,j);
//  	scanf("%d",&OGmatrix[i][j]);
//  }
//  }
//   int transposematrix[MAX_rows][MAX_cols];
//    transpose_new(OGmatrix,rows,cols,transposematrix);
//  printf("The new transpode matrix is \n");
 
//  display_row(transposematrix,cols,rows);
//  transpose_itself(OGmatrix,rows,cols);
//  printf("the itself matrix: \n");
//  display_row(OGmatrix,cols,rows);
//  return 0;
// }
// #include<stdio.h>
// #include<string.h>
// int main(){
//     char str[50];
//     printf("Enter string \n");
//     gets(str);
//     int length = strlen(str);
//     for(int i=0;i<length;i++){
//         if(str[i]>='a'&&str[i]<='z'){

//         }
//         else if(str[i]>='A'&&str[i]<='Z'){

//         }
//         else 
//         printf("%c",str[i]);
//     }
// }
/*Write a function that receives S integers and returns the sum, and an average of these numbers.
Callthis function from main ( ) and print the results in main ()*/
/*#include<stdio.h>
int avg(int arr[],int n){
    int sum=0;
    for(int i=0;i<n;i++){
        sum+= arr[i];
    }
    int average = sum/n;
    return average;
}
int sum(int arr[],int n){
    for(int i=0;i<n;i++){
        printf("Enter %d number \n",i+1);
        scanf("%d",&arr[i]);
    }
    int sum=0;
    for(int i=0;i<n;i++){
        sum+= arr[i];
    }
    return sum;
}
int main(){
    int n;
    printf("Enter no. of integers\n");
    scanf("%d",&n);
    int arr[n];
    printf("Sum of integers is : %d \n",sum(arr,n));
    printf("Average of integers is : %d \n",avg(arr,n));
}*/
/*#include<stdio.h>
typedef struct date{
    int month;
    int date;
    int year;
}date;
int main(){
    date d[2];
    for(int i=0;i<n;i++){
        printf("Enter date ");
        scanf("%d",&d[i].date);
        printf("Enter month ");
        scanf("%d",&d[i].month);
        printf("Enter year ");
        scanf("%d",&d[i].year);
    }
    if(d[0].date==d[1].date){
        if(d[0].month==d[1].month){
            if(d[0].year==d[1].year){
                printf("EQUAL");
            }
            else
            printf("UNEQUAL");
        }
        else
        printf("UNEQUAL");
    }
    else
    printf("UNEQUAL");
}*/
/*#include<stdio.h>
#include<string.h>
int main(){
char str[50];
printf("Enter a character:");
gets(str);
int length=strlen(str);
int arr[50];
for(int i=0;i<length;i++)
{
arr[i]=str[i];
if(arr[i]>=65&&arr[i]<=90){

}
if(arr[i]>=97&&arr[i]<=122){

}
else
printf("%s",str);
}
}*/
/*#include <stdio.h> // Include the standard input/output header file.

int main() {
    int no_row, c = 1, blk, i, j; // Declare variables for row count, pattern counter, and loop control.

    // Prompt the user to input the number of rows.
    printf("Input number of rows: ");
    scanf("%d", &no_row); // Read the input from the user.

    // Outer loop for iterating over rows.
    for (i = 0; i < no_row; i++) {
        // Inner loop for printing spaces.
        for (blk = 1; blk <= no_row - i; blk++)
            printf("  ");

        // Inner loop for generating and printing pattern.
        for (j = 0; j <= i; j++) {
                        if (j == 0 || i == 0) // If it's the first column or first row, set c to 1.
                c = 1;
            else
                c = c * (i - j + 1) / j; // Calculate the next pattern value.
            printf("% 4d", c); // Print the pattern value.
        }

        printf("\n"); // Move to the next row.
    }

    return 0; // Return 0 to indicate successful execution.
}*/
/*#include<stdio.h>
#include<math.h>
int length(int n){
    if(n==0)
    return 0;
    else
    return length(n/10)+1;
}
int reverse(int n){
    int a = n%10;
    int b = length(n) -1;
    if(n==0)
    return 0;
    else
    return  (a*pow(10,b)) + reverse(n/10) ;
}
int main(){
    int n;
    printf("Enter n ");
    scanf("%d",&n);
    int reverseNum = reverse(n);
    printf("%d",reverseNum);
}*/
#include<stdio.h>
#include<math.h>

void pattern(int n){
   int i,j,space;
   int d=1;
   for(i=1;i<=n;i++){
    for(space=1;space<=(n-i);space++){
        printf(" ");
    }
    for(j=1;j<=i;j++){
        printf("%d ",d);
        d++;
    }
    
    
printf(" \n");
   }
}
   void patter2(int n){
    int c = (pow(n-1,2)/2)+n/2;
    for(int i=1;i<n;i++){
        for(int space=1;space<=i;space++){
        printf(" ");
    }
    for(int j=1;j<=n-i;j++){
        printf("%d ",c);
        c--;
    }
    printf("\n");
    }
   }
   


int main (){
    int n;
    printf("Enter n for number of lines\n");
    scanf("%d",&n);
    pattern(n);
    patter2(n);
    return 0;
}
