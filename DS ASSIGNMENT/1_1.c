#include<stdio.h>
void pattern(int n){
    for(int i=0;i<n;i++){
        for(int j=1;j<=n-i-1;j++){
            printf(" ");
        }
        for(int k=1;k<=i+1;k++){
            printf("%d",k%10);
        }
        for(int k=i;k>0;k--){
            printf("%d",k%10);
        }
        printf("\n");
    }
}
int main(){
    int row;
    printf("Enter the number of row : ");
    scanf("%d",&row);
    // Printing pattern
    pattern(row);
}