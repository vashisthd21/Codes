#include<stdio.h>

void transpose(int mat[][],int n,int m){
    for(int i = 0;i<n;i++){
        for(int j = i+1;j<m;j++){
            // swap(mat[i][j],mat[j][i]);
            int temp = mat[i][j];
            mat[i][j] = mat[j][i];
             
        }
    }
    return ;
}
int main(){
    int n,m;
    printf("Enter no of rows : ");
    scanf("%d",n);
    printf("Enter no of cols : ");
    scanf("%d",m);
    int a[n][m];
    printf("Enter values of matrix ----------\n");
    for(int i =0;i<n;i++){
        for(int j = 0;j<m;j++){
            scanf(a[i][j]);
        }
    }
    transpose(a);
    printf("The matrix after transpose is -----------\n");
    for(int i = 0;i<n;i++){
        for(int j = 0;j<m;j++){
            printf("%d ",a[i][j]);
        }
        printf("\n");
    }
    return 0;
}