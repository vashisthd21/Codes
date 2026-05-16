#include<stdio.h>
#include<stdlib.h>
#include<string.h>
#define size 100
int main(){
    char str[size];
    printf("Enter string\n");
    gets(str);
    int len = strlen(str);
    char str1[size];
    strcpy(str1,str);
    printf("Copied String is : ");
    for (int i=0 ;i<len;i++){
        printf("%c",str1[i]);
    }
}