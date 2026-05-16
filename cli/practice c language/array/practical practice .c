// #include<stdio.h>
// int sum(int num){
//     if(num==0)
//     return 0;
//     else 
//     return num%10 + sum(num/10);
// }
// int reverse(int num){
//     if(num==0)
//     return 0;
    
// }
// int main(){
//     int num;
//     printf("Enter a positive integer \n");
//     scanf("%d",&num);
//     printf("Sum of digits is : %d\n",sum(num));
// }
/*#include<stdio.h>
#include<string.h>
typedef struct customers{
    char name[50];
    int balance ;
    long acc_no;
}cust ;
int main(){
    struct customers cust[200];
    int n;
    printf("Enter no. of customers (maximum 200)\n");
    scanf("%d",&n);
    for(int i=0;i<n;i++){
        printf("Name - ");
        scanf("%s",&cust[i].name);
        printf("Acc No. : ");
        scanf("%ld",&cust[i].acc_no);
        printf("Balance : ");
        scanf("%d",&cust[i].balance);
    }
    int amount;
    long accno;
    int choice;
    printf("Enter acc no.\n");
    scanf("%ld",&accno);
    printf("Enter amount to be deposit or withdraw\n");
    scanf("%d",&amount);
    printf("Enter choice (1 for deposit, 0 for withdrawal)\n");
    scanf("%d",&choice);
    if(choice == 1){
        printf("Thanks for Your Deposit \n");
    }
    else{
    for(int i=0;i<n;i++){
        if(accno == cust[i].acc_no){
            if(amount > cust[i].balance){
                printf("The balance is insufficient for the specified withdrawal\n");
            }
        }
    }
    }
}*/
/*#include <stdio.h>
#include <stdlib.h>
#include <time.h>

int main() {
    int numberToGuess, guess, attempts = 0;
    int lowerLimit = 1, upperLimit = 100; // You can modify these limits as needed

    // Generate a random number within the specified range
    srand(time(0));
    numberToGuess = (rand() % (upperLimit - lowerLimit + 1)) + lowerLimit;

    printf("Guess the number between %d and %d: ", lowerLimit, upperLimit);
    
    do {
        scanf("%d", &guess);
        attempts++;

        if (guess == numberToGuess) {
            printf("Congratulations! You guessed the number %d correctly in %d attempts.\n", numberToGuess, attempts);
            break;
        } else if (guess < numberToGuess) {
            printf("Try guessing a higher number: ");
        } else {
            printf("Try guessing a lower number: ");
        }
    } while (1);

    return 0;
}*/
// WAP to remove all the characters of a string except alphabets.
/*#include<stdio.h>
#include<string.h>
void removeNonAlphabetCharacters(char str[]){
    int n = strlen(str), i;
    for(i=0;i<n;i++){
        if(str[i]>'a'&&str[i]<'z'){
            printf("%c",str[i]);
        }
        if(str[i]>'A'&&str[i]<'Z'){
            printf("%c",str[i]);
        }
    }
}
int main(){
    int size;
    printf("Enter size of string \n");
    scanf("%d",&size);
    char str[size];
    scanf("%s",str);
    printf("String after removing non-alphabetic characters is :\n");
    removeNonAlphabetCharacters(str);
    return 0;
}*/
/*Find and store transpose of a non-square matrix (i) into a new matrix,
(ii) into itself without using any extra array/matrix. Display the result as
row-wise matrix.*/
/*#include<stdio.h>
void display(int row,int col,int arr[][col]){
    int i,j;
    for(i=0;i<row;i++){
        for(j=0;j<col;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
    int row,col;
    printf("Enter no. of rows:\t");
    scanf("%d",&row);
    printf("\nEnter no. of columns:\t");
    scanf("%d",&col);
    int mat[row][col],trans_mat[col][row];
    printf("\nEnter elements of Matrix:\n");
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("mat[%d][%d] = ",i,j);
            scanf("%d",&mat[i][j]);
        }
    }
    //Finding Transpose of given matrix
    for(int i=0;i<col;i++) {
        for (int j = 0; j < row; j++) {
            trans_mat[i][j] = mat[j][i];
        }
    }
    display(col,row,trans_mat);
    return 0;
}*/
/* Write a modular program to find sum of 2 matrices. Matrices could be
non-square and orders should be read in main. Make separate functions for
(i) reading a matrix (ii) adding two matrices (iii) displaying a matrix*/
/*#include<stdio.h>
void read(int row,int col,int arr[][col]);
void add(int row,int col,int arr[][col],int row1,int col1,int arr1[][col1]);
void display(int row,int col,int arr[][col]);
int main(){
    int row,col,row1,col1;
    printf("Enter no. of row(Matrix 1) : ");
    scanf("%d",&row);
    printf("Enter no. of col(Matrix 1) : ");
    scanf("%d",&col);
    printf("Enter no. of row1(Matrix 2) : ");
    scanf("%d",&row1);
    printf("Enter no. of col1(Matrix 2) : ");
    scanf("%d",&col1);
    int arr[row][col],arr1[row1][col1];
    if(row==row1&&col==col1){
        printf("Addition is possible \n");
        read(row,col,arr);
        read(row1,col1,arr1);
        add(row,col,arr,row1,col1,arr1);
    }
    else 
    printf("Addition is not possible\n");
}
void read(int row,int col,int arr[][col]){
    printf("Enter elements of Matrix\n");
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            printf("Matrix[%d][%d] = ",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
}
void add(int row,int col,int arr[][col],int row1,int col1,int arr1[][col1]){
    int result[row][col];
    if(row==row1&&col==col1){
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            result[i][j]=0;
            result[i][j]= arr[i][j] + arr1[i][j] ;
        }
    }
}
    display(row,col,result);
}
void display(int row,int col,int arr[][col]){
    printf("Addition Matrix : \n");
    int i,j;
    for(i=0;i<row;i++){
        for(j=0;j<col;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}*/
/*Write a program to print following pattern:
      1
     1 1
    1 2 1
   1 3 3 1
  1 4 6 4 1
1 5 10 10 5 1*/
/*Write a program to generate fibonacci series upto n (i.e. given number)
using while loop as well as do- while loop.*/
/*#include<stdio.h>
int main(){
    int n;
    printf("Enter n\n");
    scanf("%d",&n);
    int fibbo[n];
    int i=2;
    fibbo[0]=0;
    fibbo[1]=1;
    while(i<=n){
        fibbo[i]= fibbo[i-1] + fibbo[i-2];
        i++;
    }
    printf("Fibbonici of %d is %d ",n,fibbo[n]);
}*/
/*Write a program to print the following pattern:
ABCDE
BCDE
CDE
DE
E*/
#include<stdio.h>
int main(){
    int n ;
    printf("Enter n\n");
    scanf("%d", &n);
    for(int i=0;i<n;i++){
        for(int j=0;j<i;j++){
            printf(" ");
        }

        printf("\n");
    }
    for(int i=0;i<n;i++){
        for(int j=5;j>0;j--){
         printf("%c",65+i);   
        }
        printf("\n");
    }
}