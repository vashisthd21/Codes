#include<stdio.h>
int scale(int temp){
    char form;
    printf("Enter Form in which u want to calculate 'c' for celsius nd 'f' for fahrenheit \n");
    scanf("%c",&form);
    if(form=='c'){
        int c;
        c=5*(temp-32)/9 ;
        printf("Required Temp in Celsius is %d",c);
        // break;
    }
    else if(form=='f'){
        int f;
        f=(9*temp/5)+32;
        printf("Required Temp in Fahrenheit is %d",f);
      
    }
    else 
    printf("you enter wrong keyword \n");
}
    int main(){
        int temp;
        printf("Enter value of temp which u want to convert in other form \n");
        scanf("%d",&temp);
        scale(temp);
        return 1;
    }