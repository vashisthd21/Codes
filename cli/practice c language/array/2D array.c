#include<stdio.h>
void printArray(int rows,int cols,int arr[][cols]){
    printf("Entered Array : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
void input(int rows,int cols,int arr[][cols]){
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("Enter value for arr[%d][%d]\n",i,j);
            scanf("%d",&arr[i][j]);
        }
    }
}
int main(){
    int rows,cols;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of colm : \n");
    scanf("%d",&cols);
    int arr[rows][cols];
    input(rows,cols,arr);
    printArray(rows,cols,arr);
}