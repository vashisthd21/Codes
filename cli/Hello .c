#include<stdio.h>
int main(){
    char ch ;
    printf("Enter ur desired character \n");
    scanf("%c",&ch);
    if (ch>='a'&&ch<='z'){
        printf("%c is a alphabet \n",ch);
    }
    else if(ch>='A'&&ch<='Z'){
        printf("%c is a alphabet \n",ch);
    }
    else if (ch>='0'&&ch<='9'){
        printf("%c is a digit or numerical value \n",ch);
    }
    else {
        printf("%c is a special character \n",ch);

    }
    return 1;
}
