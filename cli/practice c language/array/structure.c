/*#include<stdio.h>
typedef struct student{
    int roll_no;
    char section;
    float marks[3];
};
int main(){
    int n;
    printf("Enter value of n \n");
    scanf("%d",&n);
    struct student s[n];
    for(int i=0;i<n;i++){
        printf("Enter roll no. of student %d \n",i+1);
        scanf("%d",&s[i].roll_no);
        printf("Enter the section of student %d \n",i+1);
        scanf(" %c",&s[i].section);
        for(int j=0;j<3;j++){
            printf("Enter mark of T%d of student %d\n",j+1,i+1);
            scanf("%f",&s[i].marks[j]);
        }
    }
    for(int i=0;i<n;i++){
        printf("Roll No. : %d \n",s[i].roll_no);
        printf("Section : %c \n",s[i].section);
        for(int j=0;j<3;j++){
            printf("Mark of Test %d : %.2f \n",j+1,s[i].marks[j]);
        }
        printf("--------------------------------\n");
    }
    return 0;
}*/
/*#include<stdio.h>
typedef struct pokemon{
    char name[50];
    int hp;
    int speed;
} pokemon ;
int main(){
    int n;
    printf("Enter no. of Pokemons \n");
    scanf("%d",&n);
    struct pokemon p[n];
    for(int i=0;i<n;i++){
        printf("Enter name of pokemon %d\n",i+1);
        scanf("%s",p[i].name);
        printf("Enter health of pokemon \n");
        scanf("%d",&p[i].hp);
        printf("Enter speed of pokemon \n");
        scanf("%d",&p[i].speed);
    }
    for(int i=0;i<n;i++){
    printf("Name - %s\n",p[i].name);
    printf("HP - %d\n",p[i].hp);
    printf("Speed - %d\n",p[i].speed);
    printf("\n");
    }
    
}*/
/*#include<stdio.h>
typedef struct emp{
    char name[30];
    int age;
    int salary;
}emp;

int manager1(emp mng){

if(mng.age>30)
   mng.salary=55000;
   else
   mng.salary=30000;
   return mng.salary;
}
   int main(){
    struct emp emp1;
    struct emp emp2;
    struct emp manager;
   printf("Enter the salary of employee 1: ");
   scanf("%d",&emp1.salary);
   printf("Enter the salary of employee 2: ");
   scanf("%d",&emp2.salary);
   printf("Enter the age of manager :");
   scanf("%d",&manager.age);
   printf("The salry of employee 1 is %d",emp1.salary);
   printf("The salry of employee 2 is %d",emp2.salary);

    printf("Salary of manager is %d ",manager1(manager));
   
   return 0;
   }*/
   #include<stdio.h>
   typedef struct student{
    int roll_no;
    int mark;
    char name[50];
   }stu;
   int avg(int n,stu s[n]){
    int avgsum =0;
    for(int i=0;i<n;i++){
        avgsum += s[i].mark;
    }
    return avgsum/n;
   }
   int main(){
    int n;
    printf("Enter no. of students \n");
    scanf("%d",&n);
    stu s[n];
    for(int i=0;i<n;i++){
        printf("Enter marks for student %d ",i+1);
        scanf("%d",&s[i].mark);
    }
    printf("Average marks is : %d",avg(n,s));
   }