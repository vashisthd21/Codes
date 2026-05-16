// // #include<stdio.h>
// // void pattern(int n){
// //     int i,j;
// //     for(i=1;i<=n;i++){
// //         for(j=i-1;j<=i;j--){
// //             printf("%d",j);
// //         }
// //         printf(" \n");
// //     }
// // } 
// // int main(){
// //     int n;
// //     printf("Enter n\n");
// //     scanf("%d",&n);
// //     pattern(n);
// //     return 0;
// // }
// // Add number of days to a given date and find new date.
// #include<stdio.h>
// void new_date(int date,int month,int year){
//     // printf("Present Date is : ");
//     printf("%d",date);
//     switch(date){
//         case 1: case 11: case 21: case 31:
//         printf("st ");
//         break;
//         case 2: case 12: case 22:
//         printf("nd ");
//         break;
//         case 3: case 13: case 23:
//         printf("rd ");
//         break;
//         default:
//         printf("th ");
//         break;
//     } 
//     switch(month){
//         case 1: printf("January ,");
//         break;
//         case 2: printf("February ,");
//         break;
//         case 3: printf("March ,");
//         break;
//         case 4: printf("April ,");
//         break;
//         case 5: printf("May ,");
//         break;
//         case 6: printf("June ,");
//         break;
//         case 7: printf("July ,");
//         break;
//         case 8: printf("August ,");
//         break;
//         case 9: printf("September ,");
//         break;
//         case 10: printf("October ,");
//         break;
//         case 11: printf("November ,");
//         break;
//         case 12: printf("December ,");
//         break;
//         default:
//         printf("Invalid Input ");
//     }
//     printf("%d\n",year);
//     }
//     int leap_year(int year){
//         if((year%400==0)||((year%4==0)&&(year%100!=0))){
//             return 1;
//         }
//         else {
//         return 0;
//         }
//     }
//     int days_of_month(int month,int year){
//         int leapyear = leap_year(year);
//         if(leapyear==1&&month==2){
//             return 29;
//         }
//         else if(month==2){
//             return 28;
//         }
//         else if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
//             return 31;
//         }
//         else 
//          {   return 30;
//         }
//         return 0;
//     }

// int main(){
//     int date,month,year,add;
//     printf("Enter date \n");
//     scanf("%d",&date);
//     printf("Enter month \n");
//     scanf("%d",&month);
//     printf("Enter year \n");
//     scanf("%d",&year);
// printf("Type no. of days you want to add \n");
// scanf("%d",&add);
// while(add>0){
//     date++;
//     if(date>days_of_month(month,year)){
//         date=1; 
//         month++;
//     }
//     if(month>12){
//         month=1;
//         year++;
//     }
//     date--;
// }
// printf("Required New Date is :- ");
// new_date(date,month,year);
//     return 0;
// }
// c program to know the alphabet character (vowel or consonant)
/*#include<stdio.h>
void alphabet(char a){
    if(a>=65&&a<=90||a>=97&&a<=122){
        switch(a){
            case 'a': case 'e': case 'i': case 'o': case 'u': printf("Alphabet is vowel \n");
            break;
            case 'A': case 'E': case 'I': case 'O': case 'U': printf("Alphabet is vowel \n");
            break;
            default:
            printf("Alphabet is consonant \n");
        }
    }
    else 
    printf("U entered a value other than an alphabet\n");
}
int main(){
    char a;
    printf("Enter a alphabet \n");
    scanf("%c",&a);
    alphabet(a);
}*/
// match stick problem 
/*#include<stdio.h>
int main(){
    int user,computer,no_of_matchsticks =21;
    while (no_of_matchsticks != 1){
        printf("Please choose no. of matchsticks u want to select (i.e . 1,2,3,4)\n");
        scanf("%d",&user);
        if(user==1){
            computer=4;
            printf("%d matchstick/s are choosed by computer\n",computer);
        }
        else if(user==2){
            computer=3;
            printf("%d matchstick/s are choosed by computer\n",computer);
        }
        else if(user==3){
            computer=2;
            printf("%d matchstick/s are choosed by computer\n",computer);
        }
        else if(user==4){
            computer=1;
            printf("%d matchstick/s are choosed by computer\n",computer);
        }
        no_of_matchsticks= no_of_matchsticks-(user+computer);
    }
   printf("There is only one matchstick left so you lost buddy!!\n");

return 0;
}*/
// 
#include<stdio.h>
int main(){
    // int x=10,y=15,z=3;
    // if(x<y<z)
    // printf("Hello \n");
    // else
    // printf("Hii \n");
    
    
    int x=10,y=15;
    int z=x>y;
    printf("%d",z);
}