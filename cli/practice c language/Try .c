// #include<stdio.h>
// int main () {
//     int age;
//     printf ("Enter age:");
//     scanf ("%d", &age);
//     if (age>=18) {
//         printf ("adult");
//     } else {
//         printf ("not adult");
//     }
// }
#include <stdio.h>
int main()
{
    int user,computer;
    int number_of_matchsticks=21;
    while(number_of_matchsticks!=1)
   { printf("Please choose number of matchsticks 1,2,3,4:\n");
      scanf("%d",&user);
      if(user==1){
     computer=4;
     printf("the value choosed by AI is %d\n",computer);}
     if(user==2){
     computer=3;
     printf("the value choosed by AI is %d\n",computer);}
     if(user==3){
     computer=2;
     printf("the value choosed by AI is %d\n",computer);}
     if(user==4){
     computer=1;
     printf("the value choosed by AI is %d\n",computer);}
     number_of_matchsticks=number_of_matchsticks-(user+computer);
   } 
    printf("there is only one matchstick left so you lost !!");
    
    
    return 0;
    
    
    
}