
/*#include<stdio.h>
int sum_n(int n){
    int sum =0;
    if(n==1)
    return 1;
    else{
        sum = n + sum_n(n-1);
    }
    return sum;
}
int main(){
    int n;
    printf("Enter value of n \n");
    scanf("%d",&n);
    printf("Sum is %d ",sum_n(n));
}*/
// Count no of digits using recursion 
/*#include<stdio.h>
int countDigits(int num, int cnt) {
    // Base case: If number becomes 0 then return the count
    if (num == 0)
    return cnt;
    // Recursive call to increment count and decrement the number by 10
    return countDigits(num / 10, ++cnt);

}
int main(){
    int num;
    int cnt=0;
    printf("Enter value of num \n");
    scanf("%d",&num);
    printf("No of digits is %d\n",countDigits(num,cnt));
}*/
// #include<stdio.h>
// int primefactors(int num, int i) {
//     // Base case: If number becomes 0 then return the count
//     if(num/i==0)
//     return 0;
//     // Recursive call to increment count and decrement the number by 10
//     if(num%i==0){
//         printf("%d*",i);
//         return primefactors(num/i,i);
//     }
//     else 
//     return primefactors(num,i+1);
// }
// int main(){
//     int num;
//     int i=2;
//     printf("Enter value of num \n");
//     scanf("%d",&num);
//     printf("prime factors are \n");
//     primefactors(num,i);
// }
#include<stdio.h>
#include<math.h>
int fact(int x){
    int product =1;
    for(int i=1;i<=x;i++){
        product *=i;
    }
    return product;
}
float sum_series(int num, int i) {
    float sum=0;
    if(i<0)
    return 0;
    if(i%4==1){
        sum+=(pow(num,i)/fact(i));
    }
    if(i%4==3){
        sum-=(pow(num,i)/fact(i));
    }
    return (sum + sum_series(num,i-2));
   
}
int main(){
    int num;
    int i;
    printf("Enter value of num \n");
    scanf("%d",&num);
    printf("Enter value of i \n");
    scanf("%d",&i);
    
    printf("Sum of series is %.2f\n",sum_series(num,i));
}