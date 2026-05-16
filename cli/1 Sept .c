#include<stdio.h>
#include<conio.h>
int main(){
    int roll,contact;
    char name[20],branch[20],district[20],father[20],mother[20],religion[20];

    //printf("Hello world");
    printf("Enter your name..\n");
    scanf("%s",&name);
    printf("Enter your Roll No. ...\n");
    scanf("%d",&roll);
    printf("Enter your Branch ..\n");
    scanf("%s",&branch);
    printf("Enter your Father's name ..\n");
    scanf("%s",&father);
    printf("Enter your Mother's name ..\n");
    scanf("%s",&mother);
    printf("Enter your District ..\n");
    scanf("%s",&district);
    printf("Enter your Religion ..\n");
    scanf("%s",&religion);
    printf("Enter your Contact No. ..\n");
    scanf("%d",&contact);
    printf("Name - %s ",name);
    printf("\n");
    printf("Roll no- %d",roll);
    printf("\n");
    printf("Branch - %s",branch);
    printf("\n");
    printf("Father's Name - %s",father);
    printf("\n");
    printf("Mother's Name - %s",mother);
    printf("\n");
    printf("District Name - %s",district);
    printf("\n");
    printf("Religion - %s",religion);
    printf("\n");
    printf("Contact No. - %d",contact);
    printf("\n");
    printf("Thanks For Sharing Ur Details ...");



}