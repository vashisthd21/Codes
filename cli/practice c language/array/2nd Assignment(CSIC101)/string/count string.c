#include<stdio.h>
#include<stdlib.h>
#define size 100
int main() {
    int i=0,alp=0,digit=0,splch=0;
    char str[size];
    printf("Enter sentance \n");
    gets(str);
    while(str[i]!='\0')
    {
        if((str[i]>='a' && str[i]<='z') || (str[i]>='A' && str[i]<='Z'))
        {
            alp++;
        }
        else if(str[i]>='0' && str[i]<='9')
        {
            digit++;
        }
        else
        {
            splch++;
        }

        i++;
    }
    printf("No. of alphabets are : %d \n",alp);
    printf("No. of digits are : %d \n",digit);
    printf("No. of special characters are : %d \n",splch+1);
    return 0;
}