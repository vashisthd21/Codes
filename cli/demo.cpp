#include <stdio.h>
void namaste();
void bonjour();
int main(){
    char ch;
    printf("Enter 'i' if user is indian and 'f' if user is french : \n");
    scanf("%c",&ch);
    if(ch=='i')
    {
        printf("Namaste\n");
    }
    else if (ch=='f')
    {
        printf("Bonjour\n");
    }
    else 
    {
        printf("User entered invalid nationality\n");
    }
    printf("Thank You\n");
    return 0;
}