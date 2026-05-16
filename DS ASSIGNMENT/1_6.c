#include<stdio.h>
#include<string.h>
void concatinate(char* first,char* second){
    int length1 = strlen(first);
    first[length1] = ' '; 
    for(int i = length1 + 1,j=0;second[j]!='\0';i++,j++){
        first[i] = second[j];
    }
}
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
    int length = strlen(first) + strlen(second) + 2;
    concatinate(first,second);
    first[length -1] = '\0';
    display(first);

}
