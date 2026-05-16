#include<stdio.h>

void storestring()
{   char a[3][10];
    printf("enter names ");
    for(int i=0;i<3;i++)
      scanf("%s",a[i]);

     for(int i=0;i<3;i++)
        printf("%s",a[i]);
    


}

int main()
{


storestring();
return 0;

}