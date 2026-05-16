#include<stdio.h>
#include<stdlib.h>
#include<string.h>
int main(){
    char str[50];
    printf("Enter sentence \n");
    gets(str);
    int n = strlen(str);
    for(int i=0;i<=n;i++)
    {
        printf("%c ",str[n-i]);
    }
}