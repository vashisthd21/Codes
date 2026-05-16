// #include<stdio.h>
// #include<stdbool.h>
// bool check_matrix(int arr[][20],int arr1[][20],int rows,int cols,int rows1,int cols1){
//      if(rows==rows1 && cols==cols1){
//         for(int i=0;i<rows;i++){
//             for(int j=0;j<cols1;j++){
//                 if(arr[i][j]!=arr1[i][j]){
//                    return 1;
//                 }
//             }
//         }
//      }
//      return 0;
// }
// int main(){
//     int rows,cols,rows1,cols1;
//     printf("Enter no. of rows : \n");
//     scanf("%d",&rows);
//     printf("Enter no. of colm : \n");
//     scanf("%d",&cols);
//     int arr[rows][cols];
//     for(int i=0;i<rows;i++){
//         for(int j=0;j<cols;j++){
//             printf("Enter value for arr[%d][%d]\n",i,j);
//             scanf("%d",&arr[i][j]);
//         }
//     }
//     printf("Enter no. of rows(for 2nd Array) : \n");
//     scanf("%d",&rows1);
//     printf("Enter no. of colm(for 2nd Array) : \n");
//     scanf("%d",&cols1);
//     int arr1[rows1][cols1];
//     for(int i=0;i<rows1;i++){
//         for(int j=0;j<cols1;j++){
//             printf("Enter value for arr[%d][%d]\n",i,j);
//             scanf("%d",&arr1[i][j]);
//         }
//     }
    
//     if(check_matrix(arr,arr1,rows,cols,rows1,cols1)==0){
//         printf("Matrices are equal\n");
//     }
//     else{
//         printf("Matrices are different\n");
//     }
// }
#include <stdio.h>
#include <stdlib.h>
int main()
{
   int arr[50][50], arr1[50][50];
   int i, j, r1, c1, r2, c2, flag =1;
   
       printf("\n\nAccept two matrices and check whether they are equal :\n ");
       printf("-----------------------------------------------------------\n");   
  
   printf("Input Rows and Columns of the 1st matrix :");
   scanf("%d %d", &r1, &c1);

   printf("Input Rows and Columns of the 2nd matrix :");
   scanf("%d %d", &r2,&c2);
	 printf("Input elements in the first matrix :\n");
       for(i=0;i<r1;i++)
        {
            for(j=0;j<c1;j++)
            {
	           printf("arr[%d][%d] : ",i,j);
	           scanf("%d",&arr[i][j]);
            }
        } 
       printf("Input elements in the second matrix :\n");
       for(i=0;i<r2;i++)
        {
            for(j=0;j<c2;j++)
            {
	           printf("arr2[%d][%d] : ",i,j);
	           scanf("%d",&arr1[i][j]);
            }
        }   
 	 printf("The first matrix is :\n");
	 for(i=0;i<r1;i++)
	 {
	   for(j=0;j<c1 ;j++)
	     printf("% 4d",arr[i][j]);
	    printf("\n");
	 }
	 printf("The second matrix is :\n");
	 for(i=0;i<r2;i++)
	 {
	   for(j=0;j<c2 ;j++)
	     printf("% 4d",arr1[i][j]);
	    printf("\n");
	 }
   /* Comparing two matrices for equality */

   if(r1 == r2 && c1 == c2)
   {
    	printf("The Matrices can be compared : \n");
    	for(i=0; i<r1; i++)
    	{
     		for(j=0; j<c2; j++)
     		{
			if(arr[i][j] != arr1[i][j])
			{
	   			flag = 0;
	   			break;
			}
     		}
   	   }
    }
    else
    {  printf("The Matrices Cannot be compared \n");
       exit(1);
    }
    if(flag == 1 )
	printf("Two matrices are equal.\n\n");
    else
	printf("But,two matrices are not equal\n\n");
}
