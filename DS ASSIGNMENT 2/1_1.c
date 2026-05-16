#include<stdio.h>
int main(){
    int n;
    printf("Enter the number : ");
    scanf("%d",&n);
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