#include<stdio.h>
#include<math.h>
void compare_max(int a,int b,int c){ 
    if(a!=b&&b!=c){
 if(a>b){
    if(a>c)
    printf("a has max integer value among them \n");
    else 
    printf("c has max integer value among them \n");
 }
 if(b>a){
    if(b>c)
    printf("b has max integer value among them \n");
    else 
    printf("c has max integer value among them \n");
 }
    }
    else if(a==b) {
    if(a>c){
        printf("a&b have max integer value among them \n");
    }
    else 
        printf("c has max integer value among them \n");
     }
      else if(a==c) {
    if(a>b){
        printf("a&c have max integer value among them \n");
    }
    else 
        printf("b has max integer value among them \n");
     }
     else if(b==c) {
    if(b>a){
        printf("b&c have max integer value among them \n");
    }
    else 
        printf("a has max integer value among them \n");
     }
     else 
     printf("Error in Input \n");
}
void compare_min(int a,int b,int c){
    if(a!=b&&b!=c){
 if(a<b){
    if(a<c)
    printf("a has min integer value among them \n");
    else 
    printf("c has min integer value among them \n");
 }
 if(b<a){
    if(b<c)
    printf("b has min integer value among them \n");
    else 
    printf("c has min integer value among them \n");
 }
 }
 else if(a==b) {
    if(a>c){
        printf("c has min integer value among them \n");
    }
    else 
        printf("a&b have min integer value among them \n");
     }
      else if(a==c) {
    if(a>b){
        printf("b has min integer value among them \n");
    }
    else 
        printf("a&c have min integer value among them \n");
     }
     else if(b==c) {
    if(b>a){
        printf("a has min integer value among them \n");
    }
    else 
        printf("b&c have min integer value among them \n");
     }
     else 
     printf("Error in Input \n");
 }
int main(){
    int x,y,z;
    printf("Enter your 3 integers as 'a','b','c' \n");
    scanf("%d %d %d",&x,&y,&z);
    compare_max(x,y,z);
    compare_min(x,y,z);
    return 0;
} 