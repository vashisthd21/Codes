#include<stdio.h>
#include<math.h>
void divisibility_check(int x,int y){
    if(x%y==0){
        printf("%d is divisible by %d \n",x,y);
    }
    else if(x%y!=0){
        printf("%d is not divisible by %d \n",x,y);
    }
    else 
    printf("Some error in data \n");
}
int main(){
    int x,y;
    printf("Enter the number u want to divide \n");
    scanf("%d",&x);
    printf("Enter the number by which u want to divide \n");
    scanf("%d",&y);
    divisibility_check(x,y);
    }