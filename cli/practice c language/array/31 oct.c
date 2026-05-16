/*#include<stdio.h>
void display(int arr){
    printf("%d ",arr);
}
int main(){
    int size;
    printf("Enter size of array \n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printf("Required Array is : ");
    for(int i=0;i<size;i++){
        display(arr[i]);
        
    }
}*/
/*#include<stdio.h>
int sum_arr(int arr[],int size){
    int sum =0;
    for(int i=0;i<size;i++){
        sum+= arr[i];
    }
    return sum;
}
int main(){
    int size;
    printf("Enter size of array \n");
    scanf("%d",&size);
    int arr[size];
    for(int i=0;i<size;i++){
        printf("Enter value of arr[%d]\n",i);
        scanf("%d",&arr[i]);
    }
    printf("%d",sum_arr(arr,size));
}*/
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
// question 7 of assignment 2
/*#include <stdio.h>     
int main()
{
int arr[10],cl,i=0,j=5,c=1;
int first_class=0,economy=5;
while(c<=10)
{
    printf("Please type 1 for First class \n");
printf("Please type 2 for Economy section \n");
scanf("%d",&cl);
if(cl==1)
{
   if(first_class==5)
    {
        printf("First class is full.Is it acceptable to be placed in economy\n");
    continue;
    } 
     arr[first_class]=1;
     first_class++;
      printf("person %d seat no. is %d\n",c++,++i);
}
else if(cl==2)
{
     arr[economy]=1;
     economy++;
     printf("person %d seat no. is %d\n",c++,++j);
}
}
}*/
/*#include<stdio.h>
void pattern(int x){
    for(int i=1;i<=x;i++){
        printf("*");
    }
    printf("\n");
}
int main(){
    int n;
    printf("Enter n :\n");
    scanf("%d",&n);
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            printf(" ");
        }
        pattern(n);
      
       
    }
}*/
/*#include<stdio.h>
// void pattern(int x){
//     for(int i=1;i<=x;i++){
//         printf("%d",i);
//     }
//     printf("\n");
// }
int main(){
    int n;
    printf("Enter n :\n");
    scanf("%d",&n);
    for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            printf(" ");
        }
        for(int j=1;j<=i;j++){
            printf("%d",j%10);
        }
        for(int j=i;j<=i&&j>1;j--){
            printf("%d",(j-1)%10);
        }
        printf("\n");
        // pattern(n);
    }
}*/

