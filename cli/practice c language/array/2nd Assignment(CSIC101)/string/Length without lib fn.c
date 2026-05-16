#include<stdio.h>
#include<stdlib.h>
int main(){
    int i;
    char str[50];
    printf("Enter a string: ");
    gets(str);
    int len = 0;
    while(str[i]!='\0')
    {
        len++;
        i++;
    }
    printf("Length of string is %d \n",len);
    return 0;
}