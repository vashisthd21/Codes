#include<stdio.h>
#include<stdlib.h>
#include<string.h>
#define size 100
int main() {
    char str[size];
    int i,j;
    printf("Enter string\n");
    gets(str);
    int len = strlen(str);
    for(i=0;i<len;i++){
        for(j=i+1;j<len;j++){
            if(str[i]>str[j]){
                char temp = str[j];
                str[j] = str[i];
                str[i] = temp;
            }
        }
    }
    printf("\nSorted String is %s",str);
}