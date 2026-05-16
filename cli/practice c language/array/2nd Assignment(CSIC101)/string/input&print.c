#include <stdio.h>  
#include <stdlib.h>  
  
int main()
{
    char str[50];
	
    printf("\n\nAccept a string from keyboard :\n");
    printf("-----------------------------------\n"); 	
    printf("Input the string : ");
    // fgets(str, sizeof str, stdin);
    gets(str);
    printf("The string you entered is : %s\n", str);
}