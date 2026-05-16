#include<stdio.h>
#include<stdlib.h>
void check_matrix(int rows,int cols,int rows1,int cols1,int arr[][cols],int arr1[][cols1]){
    int i,j,flag=1;
    if(rows == rows1 && cols == cols1)
   {
    	printf("The Matrices can be compared : \n");
    	for(i=0; i<rows; i++)
    	{
     		for(j=0; j<cols1; j++)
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
int main(){
    printf("\n\nAccept two matrices and check whether they are equal :\n ");
    int rows,cols,rows1,cols1;
    printf("Enter no. of rows(for 1st Matrix): \n");
    scanf("%d",&rows);
    printf("Enter no. of colm(for 1st matrix): \n");
    scanf("%d",&cols);
    int arr[rows][cols];
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
    printf("Enter no. of rows(for 2nd Matrix) : \n");
    scanf("%d",&rows1);
    printf("Enter no. of colm(for 2nd Matrix) : \n");
    scanf("%d",&cols1);
    int arr1[rows1][cols1];
    for(int i=0;i<rows1;i++){
        for(int j=0;j<cols1;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr1[i][j]);
        }
    }
    check_matrix(rows,cols,rows1,cols1,arr,arr1);
}