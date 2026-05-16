// This code is done in train (having fun while coding)
/*#include<stdio.h>
char grades(float marks){
    if(marks>0&&marks<=40)
    return 'F';
    else if (marks>40&&marks<=60)
    return 'D';
    else if (marks>60&&marks<=70)
    return 'C';
    else if (marks>70&&marks<=85)
    return 'B';
    else if (marks>85&&marks<=100)
    return 'A';
    else {
        printf("you entered wrong marks ");
        
    }
    // return 'E';

}
int main(){
    float marks;
    printf("Enter your marks \n");
    scanf("%f",&marks);
    printf("Your grade is %c",grades(marks));
    return 1;

    }  */
    #include <stdio.h>
int main()
{
     //*This program is designed with the purpose of conducting survey.*//
     printf("Welcome to Neo Survey! This survey meant to gather information related to the most suited profession in a given district.\n");
     printf("Enter your id\n");
     long int id;
     scanf("%ld",&id);
     int age;
     printf("Enter your age\n");
     scanf("%d",&age);
     printf("Choose the desired profession from the below options.\nDoctor-01\nEngineer-02\nTechnician-03\nAssitant-04\nManager-05\n");
     int i;
     printf("Enter code ranging from 01 to 05 corresponding to each profession\n");
     scanf("%d",&i);
     switch(i)
     {
      case 01:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
      case 02:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
      case 03:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
      case 04:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
      case 05:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
      default:
      printf("We have recorded your response. Please proceed to next question.\n");
      break;
     }
     printf("What are your preferred working hours?\n");
     int hours;
     scanf("%d",&hours);
     printf("We have recorded your response.\nThank for sparing your valuable time.\nHave a good day!\n");
}