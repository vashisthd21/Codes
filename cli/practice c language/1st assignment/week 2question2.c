// using if-else and && operator , find max out of 3 non-distinct numbers .
#include<stdio.h>
void max(int x,int y,int z){
    if(x>y&&x>z)
    printf("x has max value among these numbers \n");
    else if(y>x&&y>z)
    printf("y has max value among these numbers \n");
    else if(z>y&&z>x)
    printf("z has max value among these numbers \n");
    else 
    printf("Your input is wrong \n");

}
int main(){
    int x,y,z;
    printf("Enter 3 numbers as 'x','y','z' \n");
    scanf("%d %d %d",&x,&y,&z);
    max(x,y,z);
    return 0;
}