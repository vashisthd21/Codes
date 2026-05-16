#include<stdio.h>
void compare_max(int a,int b,int c,int d){
 if(a>b){
    if(a>c){
        if(a>d)
        printf("a has max value among these \n");
        else
        printf("d has max value among these \n");
    }
 }
 if(b>a){
    if(b>c){
        if(b>d)
        printf("b has max value among these \n");
        else
        printf("d has max value among these \n");
    } 
 }
 if(c>a){
    if(c>b){
        if(c>d)
        printf("c has max value among these \n");
        else
        printf("d has max value among these \n");
    } 
 }

}
int main(){
    int w,x,y,z;
    printf("Enter your 4 integers \n");
    scanf("%d %d %d %d",&w,&x,&y,&z);
    compare_max(w,x,y,z);
    return 1;
    } 