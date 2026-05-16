#include<stdio.h>
void namaste();
void bonjour();
int main(){
    char ch;
    printf("Enter 'i' if user is indian 'f' if user is french : /n");
    scanf("%c",&ch);
    if(ch=='i'){
        namaste();
    }
    else if(ch=='f'){
        bonjour();
    }
    else{
        printf("User entered invalid nationallity\n");
    }
    printf("Thank You\n");
    return 0;
    
}