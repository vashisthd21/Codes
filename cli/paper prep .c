#include<stdio.h>
int main ()
{
//     int n =15, i=1;
//  int product =1;
//  while (i<=n){
//  	product = product * i;
//  	i = i +2;
 	
//  }
//   printf("Product is %d",product);
//   return 0;
int n,num=1 ;
printf("Enter value pfo n \n");
scanf("%d",&n);
int i,j;
// int n = 6;
for(i=1;i<=n;i++){
    for(j=1;j<=(n-i);j++){
        printf(" ");}
        for(int k=1;k<=i;k++){
            printf("* ");
        }
    
    printf("\n");
}
return 0;
// for(i=1;i<=n;i++){
//     for(j=1;j<=i;j++){
//         printf("%d ",num);
//         num++;
//     }
//     printf("\n");
// }
}