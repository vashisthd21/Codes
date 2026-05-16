//  Program 1 (using only if)
 #include<stdio.h>
int compare(int a,int b){
    // int a,b;
    if (a>b){
        int c=a+b;
        printf("Required value is %d\n",c);
    }
    if (a<b){
    int d=b-a;
    printf("Required value is %d\n",d);
    }
    return 1;
}
int main(){
    int a,b;
    printf("Enter value of a & b \n");
    scanf("%d %d",&a,&b);
    compare(a,b);
    return 1;
}   