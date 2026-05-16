// using nested if-else operator only, find max out of 3 non-distinct numbers .
#include<stdio.h>
void max(int x,int y,int z){
    if(x>y){
        if(x>z)
        printf("x has max value among these \n");
        else 
        printf("z has max value among these \n");
    }
    if(y>x){
        if(y>z)
        printf("y has max value among these \n");
        else 
        printf("z has max value among these \n");
    }
}
 int main(){
    int x,y,z;
    printf("Enter 3 numbers as 'x','y','z' \n");
    scanf("%d %d %d",&x,&y,&z);
    max(x,y,z);
    return 0;
}