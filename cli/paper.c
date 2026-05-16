#include<stdio.h>
int main(){
    int i,j,n;
    printf("Enter n \n");
    scanf("%d",&n);
    for(i=1;i<=n;i++){
        j=n-i;
        printf("The required combinations are \n");
        printf("[%d,%d]",i,j);

    }
    return 0;
}