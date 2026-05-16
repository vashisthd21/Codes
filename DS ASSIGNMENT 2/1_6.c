#include<stdio.h>
#include<string.h>
void display(char* str){
    int i=0;
    while(str[i]!=0){
        printf("%c",str[i]);
        i++;
    }
}
int main(){
    char first[200],second[100];
    printf("Enter 1st string : ");
    gets(first);
    printf("Enter 2nd string : ");
    gets(second);
    strcat(first,second);

    display(first);

}