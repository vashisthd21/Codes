// #include<stdio.h>
// void sorting(int arr[],int elements){
//     int temp,i,j;
//     for(i=0;i<elements;i++){
//         for(j=i+1;j<elements;j++){
//             if(arr[i]>arr[j]){
//                 temp = arr[j];
//                 arr[j] = arr[i];
//                 arr[i] = temp;
//             }
//         }
//     }
// }
// void printSortArray(int arr[],int elements){
//     printf("Sorted array is : ");
//     for(int i=0;i<elements;i++){
//         printf("%d ",arr[i]);
//     }
// }
// int main(){
//     int arr[20],elements;
//     printf("Enter no. of elements u want to store ..\n");
//     scanf("%d",&elements);
//     for(int i=0;i<elements;i++){
//         printf("Enter value of arr[%d]\n",i);
//         scanf("%d",&arr[i]);
//     }
//     sorting(arr,elements);
//     printSortArray(arr,elements);
// }
#include<stdio.h>
void sorting(int arr[][20],int rows,int colm){
    int temp,i,j;
    for(i=0;i<rows;i++){
        for(j=0;j<colm;j++){
            for(int k=j+1;k<colm;k++){
            if(arr[i][j]>arr[i][k]){
                temp = arr[i][k];
                arr[i][k] = arr[i][j];
                arr[i][j] = temp;
            }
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

void printArray(int arr[][20],int rows,int cols){
    printf("Matrix Form : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
}
void print1D(int arr[][20],int rows,int cols){
    printf("Matrix Form : \n");
    for(int i=0;i<rows;i++){
        for(int j=0;j<cols;j++){
            printf("%d ",arr[i][j]);
        }
    }
}
int main(){
    int arr[20][20],rows,colm;
    printf("Enter no. of rows : \n");
    scanf("%d",&rows);
    printf("Enter no. of columns : \n");
    scanf("%d",&colm);
    for(int i=0;i<rows;i++){
        for(int j=0;j<colm;j++){
        printf("Enter value of arr[%d][%d]\n",i,j);
        scanf("%d",&arr[i][j]);
    }
    }
    print1D(arr,rows,colm);
    sorting(arr,rows,colm);
    printArray(arr,rows,colm);
}