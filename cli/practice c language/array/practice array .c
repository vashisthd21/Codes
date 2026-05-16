/*#include<stdio.h>
int main(){
    int num;
    int brr[10];
    printf("Enter a number of five digits \n ");
    scanf("%d",&num);
    int a,b,c,d,e,x,y,z;
    a=num/10000;
    x=num%10000;
    b=x/1000;
    y=x%1000;
    c=y/100;
    z=y%100;
    d=z/10;
    e=z%10;
    int arr[]= {a,b,c,d,e};
   for(int i=0;i<5;i++)
    brr[i]= arr[i]*arr[i];
    printf("New array after squaring is : ");

    for(int i=0;i<5;i++){
        printf("%d ",brr[i]);

    }

}*/
/*#include<stdio.h>
int main(){
    int num,c;
    int max=0,min=9;
    printf("Enter a number of five digits \n");
    scanf("%d",&num);
    for(int i=0;i<5;i++){
        
        c=num%10;
        if(c>max){
            max =c;
        }
        if(c<min){
            min =c;
        }
        num=num/10;
    }
    int sum = min + max;
    printf("Sum of largest and smallest integer is : %d ",sum);
    return 0;
}*/
// Move all negative elements on one side (error aarahi h isme)
/*#include<stdio.h>
int main(){
int arr[20],elements;
int neg_arr[20],posi_arr[20],zero_arr[20];
printf("Enter no. of elements u want to store ..\n");
scanf("%d",&elements);
for(int i=0;i<elements;i++){
    printf("Enter value of arr[%d]..",i);
    scanf("%d",&arr[i]);
    }
    for(int i=0;i<elements;i++){
        if(arr[i]<0){
            for(int j=0;j<elements;j++){
                neg_arr[j]= arr[i];
            }
        }
        if(arr[i]==0){
            for(int j=0;j<elements;j++){
                zero_arr[j] =arr[i];
            }
        }
        if(arr[i]>0){
            for(int j=0;j<elements;j++){
                posi_arr[j]= arr[i];
            }
        }
    }
 for(int i=0;i<elements;i++){
    printf("%d ",neg_arr[i]);
 }
 for(int i=0;i<elements;i++){
    printf("%d ",zero_arr[i]);
 }
 for(int i=0;i<elements;i++){
    printf("%d ",posi_arr[i]);
 }
 return 0;
}*/
/*#include<stdio.h>
void sorting(int arr[],int elements){
    int temp,i,j;
    for(i=0;i<elements;i++){
        for(j=i+1;j<elements;j++){
            if(arr[i]>arr[j]){
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
    }
}
void printSortArray(int arr[],int elements){
    printf("Sorted array is : ");
    for(int i=0;i<elements;i++){
        printf("%d ",arr[i]);
    }
}
int main(){
    int arr[20],elements;
    printf("Enter no. of elements u want to store ..\n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    sorting(arr,elements);
    printSortArray(arr,elements);
}*/
/*#include<stdio.h>
void sorting(int arr[],int elements){
    int temp,i,j;
    for(i=0;i<elements;i++){
        for(j=i+1;j<elements;j++){
            if(arr[i]>arr[j]){
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
      
    }
}
void printSortArray(int arr[],int elements){
    printf("Sorted array is : ");
    for(int i=0;i<elements;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int kth_Largest_element(int arr[],int elements,int key){
    int maxi=arr[elements-key];
    return maxi;
}
int main(){
    int arr[20],elements,key;
    printf("Enter no. of elements u want to store ..\n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printf("Enter value of 'k'(where k stands for kth largest element)\n");
    scanf("%d",&key);
    sorting(arr,elements);
    printSortArray(arr,elements);
    printf("%dth largest value is : %d\n",key,kth_Largest_element(arr,elements,key));
    printf("Thanks for visiting \n");
}*/
// count frequency of a integer or input 
#include<stdio.h>
void frequency_of_element(int arr[],int elements){
    int count;
    for(int i=0;i<elements;i++){
     count =0;
        for(int j=0;j<elements;j++){
            if(arr[i]==arr[j])
            {count ++;}
        }
        printf("%d occurs %d times \n",arr[i],count);
    }
}
int main(){
    int arr[20],elements;
    printf("Enter no. of elements u want to store ..\n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    frequency_of_element(arr,elements);
}
/*
#include<stdio.h>
void printArray(int arr[],int elements){
    printf("Entered Array is : ");
    for(int i=0;i<elements;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void even_array(int arr[],int elements){
    int even[20],j=0;
    int count=0;
    for(int i=0;i<elements;i++){
        if(arr[i]%2==0){
            count++;
        }
    }
    printf("No of even terms are : %d\n",count);
    for(int i=0;i<elements;i++){
        if(arr[i]%2==0){
            even[j]=arr[i];
            j++;
        }
    }
    // printf("Array of even elements is : ");
    // for(int i=0;i<count;i++){
    //     printf("%d ",even[i]);
    // }
    // printf("\n");
    printArray(even,count);
}
void odd_array(int arr[],int elements){
    int odd[20],j=0;
    int count=0;
    for(int i=0;i<elements;i++){
        if(arr[i]%2==1){
            count++;
        }
    }
    printf("No of odd terms are : %d\n",count);
    for(int i=0;i<elements;i++){
        if(arr[i]%2==1||arr[i]%2==-1){
            odd[j]=arr[i];
            j++;
        }
    }
    // printf("Array of odd elements is : ");
    // for(int i=0;i<count;i++){
    //     printf("%d ",odd[i]);
    // }
    // printf("\n");
    printArray(odd,count);
}
int main(){
    int arr[20],elements;
    printf("Enter no. of elements u want to store ..\n");
    scanf("%d",&elements);
    for(int i=0;i<elements;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printArray(arr,elements);
    even_array(arr,elements);
    odd_array(arr,elements);
}*/
// take input in 2D array & print it in matrix form 
/*#include<stdio.h>
void printArray(int arr[][20],int rows,int cols){
    printf("Matrix Form : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
    int arr[20][20];
    int rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printArray(arr,rows,cols);
}*/
// Addition of two matrices 
/*#include<stdio.h>
void printArray(int result[][20],int rows,int cols){
    printf("Addition Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",result[i][j]);
        }
        printf("\n");
    }
}
void addition_of_matrix(int arr[][20],int arr1[][20],int rows,int cols,int rows1,int cols1){
     int result[20][20];
     if(rows==rows1 && cols==cols1){
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                result[i][j]=arr[i][j] + arr1[i][j];
            }
        }
    }
    printArray(result,rows,cols);
}
int main(){
    int arr[20][20],arr1[20][20];
    int rows,cols,rows1,cols1;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Enter no. of rows(for 2nd Array) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of colm(for 2nd Array) : \n");
    scanf("%d",&cols1);
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    // int result[20][20];
    addition_of_matrix(arr,arr1,rows,cols,rows1,cols1);
}*/
// Substraction of two arrays 
/*#include<stdio.h>
void printArray(int result[][20],int rows,int cols){
    printf("substraction Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",result[i][j]);
        }
        printf("\n");
    }
}
void substraction_of_matrix(int arr[][20],int arr1[][20],int rows,int cols,int rows1,int cols1){
     int result[20][20];
     if(rows==rows1 && cols==cols1){
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                result[i][j]=arr[i][j] - arr1[i][j];
            }
        }
    }
    printArray(result,rows,cols);
}
int main(){
    int arr[20][20],arr1[20][20];
    int rows,cols,rows1,cols1;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Enter no. of rows(for 2nd Array) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of colm(for 2nd Array) : \n");
    scanf("%d",&cols1);
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    // int result[20][20];
    substraction_of_matrix(arr,arr1,rows,cols,rows1,cols1);
}*/
// multiplication of a matrix
/*
#include<stdio.h>
void printArray(int result[][40],int rows,int cols1){
    printf("Multiplication Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",result[i][j]);
        }
        printf("\n");
    }
}
void multiplication_of_matrix(int arr[][20],int arr1[][20],int rows,int cols,int rows1,int cols1){
    int result[40][40],sum;
    if((cols != rows1)){
        printf("Multiplication is not possible ..\n");
    }
    else{
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols1;j++){
                result[i][j] = 0;
                for(int i=0;i<rows;i++){
                    for(int j=0;j<cols1;j++){
                        sum =0;
                        for(int k=0;k<cols;k++){
                            sum += (arr[i][k]*arr1[k][j]);
                            result[i][j]=sum;
                        }
                    }
                }
            }
        }
    }
    printArray(result,rows,cols1);
}
int main(){
    int arr[20][20],arr1[20][20];
    int rows,cols,rows1,cols1;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Enter no. of rows(for 2nd Array) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of colm(for 2nd Array) : \n");
    scanf("%d",&cols1);
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    // int result[20][20];
    multiplication_of_matrix(arr,arr1,rows,cols,rows1,cols1);
}*/
// sum of diagonal elements
/*#include<stdio.h>
int sum_of_diagonal_elements(int arr[][10],int rows,int cols){
    int sum =0;
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            if(i==j){
                sum+= arr[i][j];
            }
        }
    }
    return sum;
}
int main(){
    int arr[10][10],rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Sum of diagonal elements is : %d\n",sum_of_diagonal_elements(arr,rows,cols));
}*/
// transpose matrix
/*#include<stdio.h>
void transposeArray(int arr[][10],int rows,int cols1){
    printf("Transpose Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",arr[j][i]);
        }
        printf("\n");
    }
}
void printArray(int arr[][10],int rows,int cols1){
    printf("Matrix is : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols1;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
     int arr[10][10],rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printArray(arr,rows,cols);
    transposeArray(arr,rows,cols);
}*/
// lower triangular matrix
/*#include<stdio.h>
void lower_triangular(int arr[][10],int row,int colm){
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            if(i>j){
                arr[i][j]=0;
            }
        }
    }
}
void printArray(int arr[][10],int row,int colm){
    printf("Matrix is : \n");
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
    int arr[10][10],row,colm;
    printf("Enter no. of rows : \n");
    scanf("%d",&row);
    printf("Enter no. of colm : \n");
    scanf("%d",&colm);
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    lower_triangular(arr,row,colm);
    printArray(arr,row,colm);
}*/
// upper triangular matrix
/*#include<stdio.h>
void upper_triangular(int arr[][10],int row,int colm){
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            if(i<j){
                arr[i][j]=0;
            }
        }
    }
}
void printArray(int arr[][10],int row,int colm){
    printf("Matrix is : \n");
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
int main(){
    int arr[10][10],row,colm;
    printf("Enter no. of rows : \n");
    scanf("%d",&row);
    printf("Enter no. of colm : \n");
    scanf("%d",&colm);
    for(int i=0;i<row;i++){
        for(int j=0;j<colm;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    upper_triangular(arr,row,colm);
    printArray(arr,row,colm);
}*/
// #include <cs50.h>
// #include <stdio.h>

// int main(void)
// {
//    int i,j,n;
//     printf("Enter n \n");
//     do(scanf("%d",&n);)
//     while(n>0&&n<9);
//     for(i=1;i<=n;i++){
//         for(j=1;j<=n;j++){
//             if(i+j>n){
//                 printf("#");
//             }
//             else
//             printf(" ");
//         }
//         printf("\n");
//     }
// }
// #include <stdio.h>

// int main(void)
//   {
//    int n,i;
   
//    do{
//     printf("Enter the height of tower\n");
//     scanf("%d",&n);
//     if(n==9){
//         n=2;
//     }
//     }
//      while(n<1 || n>8);
//    for(i=0;i<n;i++)
//    {
//     for(int j=i+1;j<n;j++)
//     {
//         printf(" ");
//     }
//     for(int k=0;k<=i;k++)
//     printf("#");
//     printf("\n");
//    }
// }
// C Program to Demonstrate
// a Hollow Star Pyramid
/*#include <stdio.h>

int main()
{
	int i, space, n = 4, j = 0;

	// first for loop is used to
	// iterate number of rows
	for (i = 0; i < n - 1; i++) {

		// second for loop is used to print spaces
		for (space = 1; space < n - i; space++) {
			printf(" ");
		}
		// third for loop is used
		// to print the required
		// pattern
		for (j = 0; j <= 2 * i; j++) {
			if (j == 0 || j == 2 * i)
				printf("*");
			else
				printf(" ");
		}
		// print the new line after every row
		printf("\n");
	}
	// used to print last row
	for (i = 0; i < 2 * n - 1; i++) {
		printf("*");
	}
	return 0;
}*/
