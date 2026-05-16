#include<stdio.h>
#include<stdlib.h>
#include<string.h>
int main(){
    char str1[50],str2[50];
    int flag =0;
    printf("Enter the first string: ");
    gets(str1);
    printf("Enter the second string: ");
    gets(str2);
    int len1=strlen(str1),len2=strlen(str2);
    if(len1==len2){
        for(int i=0;i<len1;i++){
            if(str1[i]!=str2[i]){
                flag =1;
            }
        }
    }
    else {flag=1;}
    if(flag ==0){
        printf("Strings are same \n");
    }
    else {printf("Strings are not same\n");}
}