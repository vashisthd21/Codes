#include<stdio.h>
#include<stdlib.h>
int main(){
    FILE* fp;
    char str[100];
    fp = fopen("hello.txt","w");
    printf("Enter the string : ");
    gets(str);
    fputs(str,fp);
    fclose(fp);
}